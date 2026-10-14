package com.acme.finance.spendctl.receipt.request;

public final class RegionalReceiptRules {
    private RegionalReceiptRules() {}

    /** Starts a regional receipt rule in status created. */
    public static RegionalReceiptRule newRegionalReceiptRule(String code, String title) {
        return new RegionalReceiptRule(code, title, 0.0, 0, 0, 0, 0, 0.0, RegionalReceiptRuleStatus.CREATED);
    }
}
