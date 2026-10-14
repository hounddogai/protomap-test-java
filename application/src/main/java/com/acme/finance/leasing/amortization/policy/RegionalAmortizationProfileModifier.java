package com.acme.finance.leasing.amortization.policy;

/** One step of the regional amortization profile calculation. */
public interface RegionalAmortizationProfileModifier {
    String describe();

    double adjust(RegionalAmortizationProfile item, double value);
}
