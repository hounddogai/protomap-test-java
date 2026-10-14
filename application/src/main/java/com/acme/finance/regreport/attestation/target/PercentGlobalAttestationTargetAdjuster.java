package com.acme.finance.regreport.attestation.target;

public record PercentGlobalAttestationTargetAdjuster(double percent) implements GlobalAttestationTargetAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(GlobalAttestationTarget item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
