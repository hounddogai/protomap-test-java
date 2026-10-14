package com.acme.finance.spendctl.vendorspend.spendmilestone;

public record DefaultVendorSpendGroupMarginOffsetAdjuster(double weight) implements DefaultVendorSpendGroupAdjuster {
    @Override
    public String describe() {
        return String.format("plus margin times %s", weight);
    }

    @Override
    public double adjust(DefaultVendorSpendGroup item, double value) {
        return value + item.getMargin() * weight;
    }
}
