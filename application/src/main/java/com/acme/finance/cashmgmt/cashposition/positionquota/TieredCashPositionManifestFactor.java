package com.acme.finance.cashmgmt.cashposition.positionquota;

/** One step of the tiered cash position manifest calculation. */
public interface TieredCashPositionManifestFactor {
    String describe();

    double adjust(TieredCashPositionManifest item, double value);
}
