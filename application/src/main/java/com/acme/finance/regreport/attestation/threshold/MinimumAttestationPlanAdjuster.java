package com.acme.finance.regreport.attestation.threshold;

public record MinimumAttestationPlanAdjuster(double minimum) implements AttestationPlanAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(AttestationPlan item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
