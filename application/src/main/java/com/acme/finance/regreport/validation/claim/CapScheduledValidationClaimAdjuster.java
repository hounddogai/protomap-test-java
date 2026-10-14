package com.acme.finance.regreport.validation.claim;

public record CapScheduledValidationClaimAdjuster(double cap) implements ScheduledValidationClaimAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ScheduledValidationClaim item, double value) {
        return Math.min(value, cap);
    }
}
