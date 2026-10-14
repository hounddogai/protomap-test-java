package com.acme.finance.regreport.attestation.mapping;

public record CapStrictAttestationQuotaAdjuster(double cap) implements StrictAttestationQuotaFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(StrictAttestationQuota item, double value) {
        return Math.min(value, cap);
    }
}
