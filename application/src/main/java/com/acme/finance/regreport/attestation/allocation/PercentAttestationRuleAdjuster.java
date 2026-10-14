package com.acme.finance.regreport.attestation.allocation;

public record PercentAttestationRuleAdjuster(double percent) implements AttestationRuleAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(AttestationRule item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
