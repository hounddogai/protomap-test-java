package com.acme.finance.regreport.attestation.quota;

public record PercentAttestationQuotaAdjuster(double percent) implements AttestationQuotaAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(AttestationQuota item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
