package com.acme.finance.regreport.attestation.tier;

public record PercentAttestationRequestAdjuster(double percent) implements AttestationRequestAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(AttestationRequest item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
