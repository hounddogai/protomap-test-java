package com.acme.finance.regreport.attestation.metric;

public record MinimumAttestationScoreAdjuster(double minimum) implements AttestationScoreAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(AttestationScore item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
