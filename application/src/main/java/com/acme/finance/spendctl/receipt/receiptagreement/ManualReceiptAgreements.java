package com.acme.finance.spendctl.receipt.receiptagreement;

public final class ManualReceiptAgreements {
    private ManualReceiptAgreements() {}

    /** Starts a manual receipt agreement in status idle. */
    public static ManualReceiptAgreement newManualReceiptAgreement(String code, String label) {
        return new ManualReceiptAgreement(
                code,
                label,
                "",
                false,
                0.0,
                "",
                "",
                "",
                0.0,
                ManualReceiptAgreementStatus.IDLE);
    }
}
