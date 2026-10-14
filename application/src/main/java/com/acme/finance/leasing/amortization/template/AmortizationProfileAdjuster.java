package com.acme.finance.leasing.amortization.template;

/** One step of the amortization profile calculation. */
public interface AmortizationProfileAdjuster {
    String describe();

    double adjust(AmortizationProfile item, double value);
}
