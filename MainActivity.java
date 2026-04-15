package com.example.practical;

import androidx.fragment.app.FragmentActivity;
import android.os.Bundle;

import com.google.android.gms.maps.*;
import com.google.android.gms.maps.model.*;

public class MainActivity extends FragmentActivity implements OnMapReadyCallback {

    GoogleMap mMap;

    @Override
    protected void onCreate(Bundle savedInstanceState) 
    {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        SupportMapFragment mapFragment =
                (SupportMapFragment) getSupportFragmentManager()
                        .findFragmentById(R.id.map);

        mapFragment.getMapAsync(this);
    }

    public void onMapReady(GoogleMap googleMap) 
    {

        mMap = googleMap;

        mMap.getUiSettings().setZoomControlsEnabled(true);

        mMap.setMapType(GoogleMap.MAP_TYPE_TERRAIN);

        LatLng pune = new LatLng(18.5204, 73.8567);

        mMap.addMarker(new MarkerOptions().position(pune).title("Pune"));
        mMap.moveCamera(CameraUpdateFactory.newLatLngZoom(pune, 10));
    }
}