package com.acme.finance.credit.creditline.slot;

public final class PendingCreditLineAgreements {
    private PendingCreditLineAgreements() {}

    /** Starts a pending credit line agreement in status draft. */
    public static PendingCreditLineAgreement newPendingCreditLineAgreement(String code, String title) {
        return new PendingCreditLineAgreement(
                code,
                title,
                0,
                0,
                0.0,
                "",
                0.0,
                0,
                0.0,
                0,
                "",
                PendingCreditLineAgreementStatus.DRAFT);
    }
}
