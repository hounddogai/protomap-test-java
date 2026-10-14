package com.acme.finance.regreport.attestation.attestationclaim;

public record RegionalAttestationNoticeStartsAtOffsetAdjuster(double weight) implements RegionalAttestationNoticeStep {
    @Override
    public String describe() {
        return String.format("plus starts at times %s", weight);
    }

    @Override
    public double adjust(RegionalAttestationNotice item, double value) {
        return value + (double) item.getStartsAt() * weight;
    }
}
