package com.acme.finance.spendctl.receipt.score;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingReceiptGroupAdjuster(double step) implements ReceiptGroupAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ReceiptGroup item, double value) {
        return Numbers.roundTo(value, step);
    }
}
