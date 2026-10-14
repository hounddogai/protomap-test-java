package com.acme.finance.taxops.withholding.bundle;

public record PercentWithholdingMilestoneAdjuster(double percent) implements WithholdingMilestoneStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(WithholdingMilestone item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
