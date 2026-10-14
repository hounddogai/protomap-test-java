package com.acme.finance.spendctl.purchasecard.policy;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingManualPurchaseCardSlotAdjuster(double step) implements ManualPurchaseCardSlotFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ManualPurchaseCardSlot item, double value) {
        return Numbers.roundTo(value, step);
    }
}
