package com.acme.finance.spendctl.receipt.notice;

public record PercentPrimaryReceiptRuleAdjuster(double percent) implements PrimaryReceiptRuleStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PrimaryReceiptRule item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
