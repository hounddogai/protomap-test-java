package com.acme.finance.regreport.attestation.mapping;

public record PercentStrictAttestationQuotaAdjuster(double percent) implements StrictAttestationQuotaFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(StrictAttestationQuota item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
