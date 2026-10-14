package com.acme.finance.fpna.driver.snapshot;

public record PercentGlobalDriverMilestoneAdjuster(double percent) implements GlobalDriverMilestoneStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(GlobalDriverMilestone item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
