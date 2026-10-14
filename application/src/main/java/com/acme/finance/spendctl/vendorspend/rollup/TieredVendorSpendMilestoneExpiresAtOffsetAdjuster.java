package com.acme.finance.spendctl.vendorspend.rollup;

public record TieredVendorSpendMilestoneExpiresAtOffsetAdjuster(
        double weight) implements TieredVendorSpendMilestoneStep {
    @Override
    public String describe() {
        return String.format("plus expires at times %s", weight);
    }

    @Override
    public double adjust(TieredVendorSpendMilestone item, double value) {
        return value + (double) item.getExpiresAt() * weight;
    }
}
