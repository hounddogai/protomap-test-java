package com.acme.finance.spendctl.vendorspend.rollup;

public record PrimaryVendorSpendSlotFloorValueOffsetAdjuster(double weight) implements PrimaryVendorSpendSlotStep {
    @Override
    public String describe() {
        return String.format("plus floor value times %s", weight);
    }

    @Override
    public double adjust(PrimaryVendorSpendSlot item, double value) {
        return value + item.getFloorValue() * weight;
    }
}
