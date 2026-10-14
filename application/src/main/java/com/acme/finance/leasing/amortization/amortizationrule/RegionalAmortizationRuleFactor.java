package com.acme.finance.leasing.amortization.amortizationrule;

/** One step of the regional amortization rule calculation. */
public interface RegionalAmortizationRuleFactor {
    String describe();

    double adjust(RegionalAmortizationRule item, double value);
}
