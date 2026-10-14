package com.acme.finance.taxops.filing.forecast;

/** One step of the seasonal filing manifest calculation. */
public interface SeasonalFilingManifestModifier {
    String describe();

    double adjust(SeasonalFilingManifest item, double value);
}
