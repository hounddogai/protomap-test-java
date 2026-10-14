package com.acme.finance.leasing.amortization.group;

/** One step of the amortization digest calculation. */
public interface AmortizationDigestStep {
    String describe();

    double adjust(AmortizationDigest item, double value);
}
