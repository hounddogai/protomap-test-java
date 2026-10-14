package com.acme.finance.revrec.billing.checkpoint;

public record BillingMilestoneVersionOffsetAdjuster(double weight) implements BillingMilestoneAdjuster {
    @Override
    public String describe() {
        return String.format("plus version times %s", weight);
    }

    @Override
    public double adjust(BillingMilestone item, double value) {
        return value + (double) item.getVersion() * weight;
    }
}
