package com.acme.finance.regreport.validation.proposal;

public record PercentScheduledValidationPlanAdjuster(double percent) implements ScheduledValidationPlanStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ScheduledValidationPlan item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
