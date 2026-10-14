package com.acme.finance.credit.exposure.snapshot;

public record PercentExposurePlanAdjuster(double percent) implements ExposurePlanStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ExposurePlan item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
