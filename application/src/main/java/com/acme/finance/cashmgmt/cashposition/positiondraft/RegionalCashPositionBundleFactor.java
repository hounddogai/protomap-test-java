package com.acme.finance.cashmgmt.cashposition.positiondraft;

/** One step of the regional cash position bundle calculation. */
public interface RegionalCashPositionBundleFactor {
    String describe();

    double adjust(RegionalCashPositionBundle item, double value);
}
