package com.acme.finance.cashmgmt.forecast.manifest;

/** One step of the forecast manifest calculation. */
public interface ForecastManifestModifier {
    String describe();

    double adjust(ForecastManifest item, double value);
}
