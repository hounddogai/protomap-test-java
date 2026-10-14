package com.acme.finance.closeops.reconciliation.agreement;

public final class ReconciliationAgreements {
    private ReconciliationAgreements() {}

    /** Starts a reconciliation agreement in status idle. */
    public static ReconciliationAgreement newReconciliationAgreement(String code, String name) {
        return new ReconciliationAgreement(code, name, 0.0, 0, 0.0, ReconciliationAgreementStatus.IDLE);
    }
}
