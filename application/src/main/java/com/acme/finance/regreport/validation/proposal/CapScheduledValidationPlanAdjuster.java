package com.acme.finance.regreport.validation.proposal;

public record CapScheduledValidationPlanAdjuster(double cap) implements ScheduledValidationPlanStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ScheduledValidationPlan item, double value) {
        return Math.min(value, cap);
    }
}
