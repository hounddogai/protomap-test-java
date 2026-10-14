package com.acme.finance.regreport.validation.claim;

public record MinimumScheduledValidationClaimAdjuster(double minimum) implements ScheduledValidationClaimAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ScheduledValidationClaim item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
