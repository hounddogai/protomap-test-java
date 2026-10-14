package com.acme.finance.regreport.validation.proposal;

public record MinimumScheduledValidationPlanAdjuster(double minimum) implements ScheduledValidationPlanStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ScheduledValidationPlan item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
