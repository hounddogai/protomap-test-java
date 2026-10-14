package com.acme.finance.spendctl.receipt.rule;

public final class ReceiptRules {
    private ReceiptRules() {}

    /** Starts a receipt rule in status new. */
    public static ReceiptRule newReceiptRule(String code, String title) {
        return new ReceiptRule(code, title, 0.0, "", "", "", false, 0.0, "", 0.0, ReceiptRuleStatus.NEW);
    }
}
