package com.acme.finance.leasing.amortization.template;

/** One step of the pending amortization template calculation. */
public interface PendingAmortizationTemplateModifier {
    String describe();

    double adjust(PendingAmortizationTemplate item, double value);
}
