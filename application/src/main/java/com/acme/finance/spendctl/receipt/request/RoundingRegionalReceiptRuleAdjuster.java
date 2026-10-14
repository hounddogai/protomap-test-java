package com.acme.finance.spendctl.receipt.request;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingRegionalReceiptRuleAdjuster(double step) implements RegionalReceiptRuleStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(RegionalReceiptRule item, double value) {
        return Numbers.roundTo(value, step);
    }
}
