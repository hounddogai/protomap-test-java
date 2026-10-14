package com.acme.finance.closeops.reconciliation.estimate;

public final class DefaultReconciliationAgreements {
    private DefaultReconciliationAgreements() {}

    /** Starts a default reconciliation agreement in status new. */
    public static DefaultReconciliationAgreement newDefaultReconciliationAgreement(String code, String label) {
        return new DefaultReconciliationAgreement(
                code,
                label,
                0.0,
                0,
                "",
                "",
                0.0,
                "",
                DefaultReconciliationAgreementStatus.NEW);
    }
}
