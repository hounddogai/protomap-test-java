package com.acme.finance.cashmgmt.cashposition.digest;

/** One step of the cash position digest calculation. */
public interface CashPositionDigestFactor {
    String describe();

    double adjust(CashPositionDigest item, double value);
}
