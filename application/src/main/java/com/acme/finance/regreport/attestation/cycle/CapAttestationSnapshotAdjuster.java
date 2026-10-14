package com.acme.finance.regreport.attestation.cycle;

public record CapAttestationSnapshotAdjuster(double cap) implements AttestationSnapshotModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(AttestationSnapshot item, double value) {
        return Math.min(value, cap);
    }
}
