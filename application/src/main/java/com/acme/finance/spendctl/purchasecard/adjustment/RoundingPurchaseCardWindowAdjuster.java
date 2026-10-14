package com.acme.finance.spendctl.purchasecard.adjustment;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPurchaseCardWindowAdjuster(double step) implements PurchaseCardWindowAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PurchaseCardWindow item, double value) {
        return Numbers.roundTo(value, step);
    }
}
