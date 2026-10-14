package com.acme.finance.closeops.reconciliation.agreement;

/** One step of the reconciliation agreement calculation. */
public interface ReconciliationAgreementAdjuster {
    String describe();

    double adjust(ReconciliationAgreement item, double value);
}
