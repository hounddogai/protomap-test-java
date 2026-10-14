package com.acme.finance.spendctl.vendorspend.milestone;

public record LenientVendorSpendMilestoneDiscountOffsetAdjuster(
        double weight) implements LenientVendorSpendMilestoneAdjuster {
    @Override
    public String describe() {
        return String.format("plus discount times %s", weight);
    }

    @Override
    public double adjust(LenientVendorSpendMilestone item, double value) {
        return value + item.getDiscount() * weight;
    }
}
