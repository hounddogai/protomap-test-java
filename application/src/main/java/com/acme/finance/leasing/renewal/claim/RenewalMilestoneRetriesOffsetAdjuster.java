package com.acme.finance.leasing.renewal.claim;

public record RenewalMilestoneRetriesOffsetAdjuster(double weight) implements RenewalMilestoneModifier {
    @Override
    public String describe() {
        return String.format("plus retries times %s", weight);
    }

    @Override
    public double adjust(RenewalMilestone item, double value) {
        return value + (double) item.getRetries() * weight;
    }
}
