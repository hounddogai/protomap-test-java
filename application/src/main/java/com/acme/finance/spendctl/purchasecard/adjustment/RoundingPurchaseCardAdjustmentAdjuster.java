package com.acme.finance.spendctl.purchasecard.adjustment;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPurchaseCardAdjustmentAdjuster(double step) implements PurchaseCardAdjustmentModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PurchaseCardAdjustment item, double value) {
        return Numbers.roundTo(value, step);
    }
}
