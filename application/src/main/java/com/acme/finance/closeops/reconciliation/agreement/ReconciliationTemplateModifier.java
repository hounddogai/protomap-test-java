package com.acme.finance.closeops.reconciliation.agreement;

/** One step of the reconciliation template calculation. */
public interface ReconciliationTemplateModifier {
    String describe();

    double adjust(ReconciliationTemplate item, double value);
}
