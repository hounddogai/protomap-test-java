package com.acme.finance.regreport.validation.manifest;

public record CapValidationClaimAdjuster(double cap) implements ValidationClaimFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ValidationClaim item, double value) {
        return Math.min(value, cap);
    }
}
