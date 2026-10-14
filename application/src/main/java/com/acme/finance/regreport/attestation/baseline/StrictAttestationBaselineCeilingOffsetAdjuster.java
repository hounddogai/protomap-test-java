package com.acme.finance.regreport.attestation.baseline;

public record StrictAttestationBaselineCeilingOffsetAdjuster(
        double weight) implements StrictAttestationBaselineAdjuster {
    @Override
    public String describe() {
        return String.format("plus ceiling times %s", weight);
    }

    @Override
    public double adjust(StrictAttestationBaseline item, double value) {
        return value + item.getCeiling() * weight;
    }
}
