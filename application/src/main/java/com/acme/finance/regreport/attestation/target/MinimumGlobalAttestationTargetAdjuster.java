package com.acme.finance.regreport.attestation.target;

public record MinimumGlobalAttestationTargetAdjuster(double minimum) implements GlobalAttestationTargetAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(GlobalAttestationTarget item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
