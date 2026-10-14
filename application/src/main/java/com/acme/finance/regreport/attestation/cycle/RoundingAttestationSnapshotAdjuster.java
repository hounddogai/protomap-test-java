package com.acme.finance.regreport.attestation.cycle;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingAttestationSnapshotAdjuster(double step) implements AttestationSnapshotModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(AttestationSnapshot item, double value) {
        return Numbers.roundTo(value, step);
    }
}
