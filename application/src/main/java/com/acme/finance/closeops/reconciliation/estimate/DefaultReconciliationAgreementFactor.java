package com.acme.finance.closeops.reconciliation.estimate;

/** One step of the default reconciliation agreement calculation. */
public interface DefaultReconciliationAgreementFactor {
    String describe();

    double adjust(DefaultReconciliationAgreement item, double value);
}
