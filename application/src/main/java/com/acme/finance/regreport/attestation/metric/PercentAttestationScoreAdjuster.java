package com.acme.finance.regreport.attestation.metric;

public record PercentAttestationScoreAdjuster(double percent) implements AttestationScoreAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(AttestationScore item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
