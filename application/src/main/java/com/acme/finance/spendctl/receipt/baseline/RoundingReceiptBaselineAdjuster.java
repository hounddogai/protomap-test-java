package com.acme.finance.spendctl.receipt.baseline;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingReceiptBaselineAdjuster(double step) implements ReceiptBaselineModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ReceiptBaseline item, double value) {
        return Numbers.roundTo(value, step);
    }
}
