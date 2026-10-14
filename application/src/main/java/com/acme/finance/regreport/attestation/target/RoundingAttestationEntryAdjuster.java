package com.acme.finance.regreport.attestation.target;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingAttestationEntryAdjuster(double step) implements AttestationEntryStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(AttestationEntry item, double value) {
        return Numbers.roundTo(value, step);
    }
}
