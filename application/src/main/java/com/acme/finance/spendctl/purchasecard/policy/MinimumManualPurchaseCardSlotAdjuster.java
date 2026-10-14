package com.acme.finance.spendctl.purchasecard.policy;

public record MinimumManualPurchaseCardSlotAdjuster(double minimum) implements ManualPurchaseCardSlotFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ManualPurchaseCardSlot item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
