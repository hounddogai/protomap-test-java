package com.acme.finance.leasing.amortization.amortizationoverride;

/** One step of the amortization template calculation. */
public interface AmortizationTemplateAdjuster {
    String describe();

    double adjust(AmortizationTemplate item, double value);
}
