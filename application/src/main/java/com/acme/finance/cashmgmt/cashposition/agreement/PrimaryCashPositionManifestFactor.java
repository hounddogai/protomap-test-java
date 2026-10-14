package com.acme.finance.cashmgmt.cashposition.agreement;

/** One step of the primary cash position manifest calculation. */
public interface PrimaryCashPositionManifestFactor {
    String describe();

    double adjust(PrimaryCashPositionManifest item, double value);
}
