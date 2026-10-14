package com.acme.finance.revrec.billing.checkpoint;

public record PercentBillingMilestoneAdjuster(double percent) implements BillingMilestoneAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(BillingMilestone item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
