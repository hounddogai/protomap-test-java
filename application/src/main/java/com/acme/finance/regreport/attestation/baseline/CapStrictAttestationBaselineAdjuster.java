package com.acme.finance.regreport.attestation.baseline;

public record CapStrictAttestationBaselineAdjuster(double cap) implements StrictAttestationBaselineAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(StrictAttestationBaseline item, double value) {
        return Math.min(value, cap);
    }
}
