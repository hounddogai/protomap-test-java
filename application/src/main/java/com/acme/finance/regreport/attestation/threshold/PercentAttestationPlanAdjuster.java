package com.acme.finance.regreport.attestation.threshold;

public record PercentAttestationPlanAdjuster(double percent) implements AttestationPlanAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(AttestationPlan item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
