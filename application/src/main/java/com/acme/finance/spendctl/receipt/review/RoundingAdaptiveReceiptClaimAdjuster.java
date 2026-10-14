package com.acme.finance.spendctl.receipt.review;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingAdaptiveReceiptClaimAdjuster(double step) implements AdaptiveReceiptClaimFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(AdaptiveReceiptClaim item, double value) {
        return Numbers.roundTo(value, step);
    }
}
