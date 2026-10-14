package com.acme.finance.spendctl.purchasecard.cardmilestone;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingAdaptivePurchaseCardBundleAdjuster(double step) implements AdaptivePurchaseCardBundleFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(AdaptivePurchaseCardBundle item, double value) {
        return Numbers.roundTo(value, step);
    }
}
