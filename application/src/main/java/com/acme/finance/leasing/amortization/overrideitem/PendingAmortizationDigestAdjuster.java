package com.acme.finance.leasing.amortization.overrideitem;

/** One step of the pending amortization digest calculation. */
public interface PendingAmortizationDigestAdjuster {
    String describe();

    double adjust(PendingAmortizationDigest item, double value);
}
