package com.acme.finance.spendctl.purchasecard.policy;

public record PercentManualPurchaseCardSlotAdjuster(double percent) implements ManualPurchaseCardSlotFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ManualPurchaseCardSlot item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
