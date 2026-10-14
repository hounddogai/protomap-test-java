package com.acme.finance.spendctl.receipt.notice;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingDefaultReceiptTemplateAdjuster(double step) implements DefaultReceiptTemplateStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(DefaultReceiptTemplate item, double value) {
        return Numbers.roundTo(value, step);
    }
}
