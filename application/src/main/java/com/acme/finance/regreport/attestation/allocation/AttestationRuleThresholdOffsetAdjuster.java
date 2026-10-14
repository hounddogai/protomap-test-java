package com.acme.finance.regreport.attestation.allocation;

public record AttestationRuleThresholdOffsetAdjuster(double weight) implements AttestationRuleAdjuster {
    @Override
    public String describe() {
        return String.format("plus threshold times %s", weight);
    }

    @Override
    public double adjust(AttestationRule item, double value) {
        return value + item.getThreshold() * weight;
    }
}
