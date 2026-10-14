package com.acme.finance.spendctl.vendorspend.rollup;

public record PercentPrimaryVendorSpendSlotAdjuster(double percent) implements PrimaryVendorSpendSlotStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PrimaryVendorSpendSlot item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
