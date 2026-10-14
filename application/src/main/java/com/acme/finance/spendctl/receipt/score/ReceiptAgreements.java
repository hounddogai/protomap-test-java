package com.acme.finance.spendctl.receipt.score;

public final class ReceiptAgreements {
    private ReceiptAgreements() {}

    /** Starts a receipt agreement in status new. */
    public static ReceiptAgreement newReceiptAgreement(String code, String title) {
        return new ReceiptAgreement(code, title, "", false, 0.0, 0, ReceiptAgreementStatus.NEW);
    }
}
