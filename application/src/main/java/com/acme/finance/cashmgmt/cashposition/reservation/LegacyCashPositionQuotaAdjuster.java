package com.acme.finance.cashmgmt.cashposition.reservation;

/** One step of the legacy cash position quota calculation. */
public interface LegacyCashPositionQuotaAdjuster {
    String describe();

    double adjust(LegacyCashPositionQuota item, double value);
}
