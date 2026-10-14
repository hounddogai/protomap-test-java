package com.acme.finance.regreport.attestation.baseline;

public record PercentStrictAttestationBaselineAdjuster(double percent) implements StrictAttestationBaselineAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(StrictAttestationBaseline item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
