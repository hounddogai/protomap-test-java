package com.acme.finance.leasing.amortization.reservation;

/** One step of the amortization estimate calculation. */
public interface AmortizationEstimateFactor {
    String describe();

    double adjust(AmortizationEstimate item, double value);
}
