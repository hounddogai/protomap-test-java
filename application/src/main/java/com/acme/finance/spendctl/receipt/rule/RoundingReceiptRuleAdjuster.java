package com.acme.finance.spendctl.receipt.rule;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingReceiptRuleAdjuster(double step) implements ReceiptRuleModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ReceiptRule item, double value) {
        return Numbers.roundTo(value, step);
    }
}
