package com.acme.finance.spendctl.purchasecard.budget;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPurchaseCardRequestAdjuster(double step) implements PurchaseCardRequestAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PurchaseCardRequest item, double value) {
        return Numbers.roundTo(value, step);
    }
}
