package com.acme.finance.spendctl.purchasecard.preference;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPurchaseCardEntryAdjuster(double step) implements PurchaseCardEntryAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PurchaseCardEntry item, double value) {
        return Numbers.roundTo(value, step);
    }
}
