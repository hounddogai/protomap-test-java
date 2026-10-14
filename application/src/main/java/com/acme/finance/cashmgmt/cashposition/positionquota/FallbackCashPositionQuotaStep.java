package com.acme.finance.cashmgmt.cashposition.positionquota;

/** One step of the fallback cash position quota calculation. */
public interface FallbackCashPositionQuotaStep {
    String describe();

    double adjust(FallbackCashPositionQuota item, double value);
}
