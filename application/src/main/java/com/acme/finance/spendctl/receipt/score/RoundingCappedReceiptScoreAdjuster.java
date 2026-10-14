package com.acme.finance.spendctl.receipt.score;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingCappedReceiptScoreAdjuster(double step) implements CappedReceiptScoreAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(CappedReceiptScore item, double value) {
        return Numbers.roundTo(value, step);
    }
}
