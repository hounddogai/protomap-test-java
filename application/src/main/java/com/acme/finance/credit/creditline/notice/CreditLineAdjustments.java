package com.acme.finance.credit.creditline.notice;

public final class CreditLineAdjustments {
    private CreditLineAdjustments() {}

    /** Starts a credit line adjustment in status proposed. */
    public static CreditLineAdjustment newCreditLineAdjustment(String code, String title) {
        return new CreditLineAdjustment(code, title, "", "", "", 0, false, "", CreditLineAdjustmentStatus.PROPOSED);
    }
}
