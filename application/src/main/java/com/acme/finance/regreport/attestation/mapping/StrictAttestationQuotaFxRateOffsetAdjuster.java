package com.acme.finance.regreport.attestation.mapping;

public record StrictAttestationQuotaFxRateOffsetAdjuster(double weight) implements StrictAttestationQuotaFactor {
    @Override
    public String describe() {
        return String.format("plus fx rate times %s", weight);
    }

    @Override
    public double adjust(StrictAttestationQuota item, double value) {
        return value + item.getFxRate() * weight;
    }
}
