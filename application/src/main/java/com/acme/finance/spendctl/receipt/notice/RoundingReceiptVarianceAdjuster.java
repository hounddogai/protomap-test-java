package com.acme.finance.spendctl.receipt.notice;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingReceiptVarianceAdjuster(double step) implements ReceiptVarianceModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ReceiptVariance item, double value) {
        return Numbers.roundTo(value, step);
    }
}
