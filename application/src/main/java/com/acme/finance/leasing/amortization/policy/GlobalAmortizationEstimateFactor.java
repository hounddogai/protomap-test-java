package com.acme.finance.leasing.amortization.policy;

/** One step of the global amortization estimate calculation. */
public interface GlobalAmortizationEstimateFactor {
    String describe();

    double adjust(GlobalAmortizationEstimate item, double value);
}
