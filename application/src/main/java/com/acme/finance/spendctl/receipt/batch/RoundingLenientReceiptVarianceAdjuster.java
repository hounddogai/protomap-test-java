package com.acme.finance.spendctl.receipt.batch;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingLenientReceiptVarianceAdjuster(double step) implements LenientReceiptVarianceAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(LenientReceiptVariance item, double value) {
        return Numbers.roundTo(value, step);
    }
}
