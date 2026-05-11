package com.example.vacaciones

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.ui.viewinterop.AndroidView
import org.osmdroid.config.Configuration
import org.osmdroid.util.GeoPoint
import org.osmdroid.views.MapView
import org.osmdroid.views.overlay.Marker

class MapActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        Configuration.getInstance().load(
            applicationContext,
            getSharedPreferences("osmdroid", MODE_PRIVATE)
        )

        val mapView = MapView(this)

        mapView.setMultiTouchControls(true)

        val mapController = mapView.controller

        mapController.setZoom(15.0)

        // mi ubicacion

        val punto = GeoPoint(
            -33.0245,
            -71.5518
        )

        mapController.setCenter(punto)

        val marcador = Marker(mapView)

        marcador.position = punto

        marcador.setAnchor(
            Marker.ANCHOR_CENTER,
            Marker.ANCHOR_BOTTOM
        )

        marcador.title = "Viña del Mar"

        mapView.overlays.add(marcador)

        mapView.invalidate()

        setContent {

            AndroidView(
                factory = {
                    mapView
                }
            )
        }
    }
}