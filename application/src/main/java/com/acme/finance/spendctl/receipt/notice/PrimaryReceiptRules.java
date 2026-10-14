package com.acme.finance.spendctl.receipt.notice;

public final class PrimaryReceiptRules {
    private PrimaryReceiptRules() {}

    /** Starts a primary receipt rule in status new. */
    public static PrimaryReceiptRule newPrimaryReceiptRule(String code, String name) {
        return new PrimaryReceiptRule(code, name, "", 0, 0, PrimaryReceiptRuleStatus.NEW);
    }
}
