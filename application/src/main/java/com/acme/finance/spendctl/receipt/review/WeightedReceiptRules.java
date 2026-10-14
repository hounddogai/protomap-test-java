package com.acme.finance.spendctl.receipt.review;

public final class WeightedReceiptRules {
    private WeightedReceiptRules() {}

    /** Starts a weighted receipt rule in status requested. */
    public static WeightedReceiptRule newWeightedReceiptRule(String code, String name) {
        return new WeightedReceiptRule(
                code,
                name,
                0,
                "",
                0.0,
                "",
                0,
                false,
                "",
                "",
                0,
                WeightedReceiptRuleStatus.REQUESTED);
    }
}
