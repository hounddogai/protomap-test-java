package com.acme.finance.spendctl.purchasecard.bundle;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPurchaseCardSlotAdjuster(double step) implements PurchaseCardSlotStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PurchaseCardSlot item, double value) {
        return Numbers.roundTo(value, step);
    }
}
