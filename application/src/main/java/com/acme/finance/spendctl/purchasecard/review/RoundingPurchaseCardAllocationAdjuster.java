package com.acme.finance.spendctl.purchasecard.review;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPurchaseCardAllocationAdjuster(double step) implements PurchaseCardAllocationModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PurchaseCardAllocation item, double value) {
        return Numbers.roundTo(value, step);
    }
}
