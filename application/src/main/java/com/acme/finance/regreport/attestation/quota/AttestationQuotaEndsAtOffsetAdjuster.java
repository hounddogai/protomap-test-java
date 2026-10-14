package com.acme.finance.regreport.attestation.quota;

public record AttestationQuotaEndsAtOffsetAdjuster(double weight) implements AttestationQuotaAdjuster {
    @Override
    public String describe() {
        return String.format("plus ends at times %s", weight);
    }

    @Override
    public double adjust(AttestationQuota item, double value) {
        return value + (double) item.getEndsAt() * weight;
    }
}
