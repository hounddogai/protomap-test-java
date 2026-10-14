package com.acme.finance.taxops.taxreturn.snapshot;

/** One step of the pending tax return template calculation. */
public interface PendingTaxReturnTemplateModifier {
    String describe();

    double adjust(PendingTaxReturnTemplate item, double value);
}
