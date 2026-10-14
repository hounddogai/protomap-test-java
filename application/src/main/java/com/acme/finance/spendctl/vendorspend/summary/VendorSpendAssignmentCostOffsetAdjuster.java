package com.acme.finance.spendctl.vendorspend.summary;

public record VendorSpendAssignmentCostOffsetAdjuster(double weight) implements VendorSpendAssignmentAdjuster {
    @Override
    public String describe() {
        return String.format("plus cost times %s", weight);
    }

    @Override
    public double adjust(VendorSpendAssignment item, double value) {
        return value + item.getCost() * weight;
    }
}
