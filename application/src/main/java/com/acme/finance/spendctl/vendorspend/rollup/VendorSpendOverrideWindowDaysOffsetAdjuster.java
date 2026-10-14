package com.acme.finance.spendctl.vendorspend.rollup;

public record VendorSpendOverrideWindowDaysOffsetAdjuster(double weight) implements VendorSpendOverrideModifier {
    @Override
    public String describe() {
        return String.format("plus window days times %s", weight);
    }

    @Override
    public double adjust(VendorSpendOverride item, double value) {
        return value + (double) item.getWindowDays() * weight;
    }
}
