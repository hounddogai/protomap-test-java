package com.acme.finance.spendctl.receipt.request;

public record CapRegionalReceiptRuleAdjuster(double cap) implements RegionalReceiptRuleStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(RegionalReceiptRule item, double value) {
        return Math.min(value, cap);
    }
}
