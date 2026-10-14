package com.acme.finance.spendctl.receipt.request;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingAdaptiveReceiptRequestAdjuster(double step) implements AdaptiveReceiptRequestStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(AdaptiveReceiptRequest item, double value) {
        return Numbers.roundTo(value, step);
    }
}
