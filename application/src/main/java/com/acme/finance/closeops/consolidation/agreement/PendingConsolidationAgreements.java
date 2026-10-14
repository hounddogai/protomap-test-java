package com.acme.finance.closeops.consolidation.agreement;

public final class PendingConsolidationAgreements {
    private PendingConsolidationAgreements() {}

    /** Starts a pending consolidation agreement in status created. */
    public static PendingConsolidationAgreement newPendingConsolidationAgreement(String code, String title) {
        return new PendingConsolidationAgreement(
                code,
                title,
                "",
                "",
                0,
                0.0,
                false,
                0,
                PendingConsolidationAgreementStatus.CREATED);
    }
}
