package com.acme.finance.spendctl.purchasecard.cardscore;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingWeightedPurchaseCardAllocationAdjuster(
        double step) implements WeightedPurchaseCardAllocationAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(WeightedPurchaseCardAllocation item, double value) {
        return Numbers.roundTo(value, step);
    }
}
