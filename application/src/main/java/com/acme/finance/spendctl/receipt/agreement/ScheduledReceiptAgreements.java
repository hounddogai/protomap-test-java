package com.acme.finance.spendctl.receipt.agreement;

public final class ScheduledReceiptAgreements {
    private ScheduledReceiptAgreements() {}

    /** Starts a scheduled receipt agreement in status idle. */
    public static ScheduledReceiptAgreement newScheduledReceiptAgreement(String code, String name) {
        return new ScheduledReceiptAgreement(
                code,
                name,
                0.0,
                0.0,
                0,
                0.0,
                0.0,
                false,
                ScheduledReceiptAgreementStatus.IDLE);
    }
}
