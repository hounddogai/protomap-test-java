package com.acme.finance.spendctl.vendorspend.bundle;

public record VendorSpendProfileExposureOffsetAdjuster(double weight) implements VendorSpendProfileAdjuster {
    @Override
    public String describe() {
        return String.format("plus exposure times %s", weight);
    }

    @Override
    public double adjust(VendorSpendProfile item, double value) {
        return value + item.getExposure() * weight;
    }
}
