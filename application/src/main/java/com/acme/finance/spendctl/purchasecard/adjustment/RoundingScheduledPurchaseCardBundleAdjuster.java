package com.acme.finance.spendctl.purchasecard.adjustment;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingScheduledPurchaseCardBundleAdjuster(double step) implements ScheduledPurchaseCardBundleFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ScheduledPurchaseCardBundle item, double value) {
        return Numbers.roundTo(value, step);
    }
}
