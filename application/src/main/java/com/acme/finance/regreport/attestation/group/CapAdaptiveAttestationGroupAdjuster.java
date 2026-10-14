package com.acme.finance.regreport.attestation.group;

public record CapAdaptiveAttestationGroupAdjuster(double cap) implements AdaptiveAttestationGroupFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(AdaptiveAttestationGroup item, double value) {
        return Math.min(value, cap);
    }
}
