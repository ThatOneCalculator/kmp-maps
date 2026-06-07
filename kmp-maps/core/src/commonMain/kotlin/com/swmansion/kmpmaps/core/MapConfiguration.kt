package com.swmansion.kmpmaps.core

public object MapConfiguration {
    private var _googleMapsApiKey: String? = null
    private var _openFreeMapStyle: String = "liberty"

    public val googleMapsApiKey: String
        get() =
            checkNotNull(_googleMapsApiKey) {
                "Google Maps API key not found. Provide it via " +
                    "`MapConfiguration.initialize(googleMapsApiKey = \"...\")`."
            }

    public val openFreeMapStyleUrl: String
        get() = "https://tiles.openfreemap.org/styles/$_openFreeMapStyle"

    public fun initialize(googleMapsApiKey: String) {
        _googleMapsApiKey = googleMapsApiKey
    }

    public fun initializeOpenFreeMap(style: String = "liberty") {
        _openFreeMapStyle = style
    }
}
