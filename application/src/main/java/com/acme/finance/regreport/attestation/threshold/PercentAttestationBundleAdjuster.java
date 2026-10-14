package com.acme.finance.regreport.attestation.threshold;

public record PercentAttestationBundleAdjuster(double percent) implements AttestationBundleAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(AttestationBundle item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
