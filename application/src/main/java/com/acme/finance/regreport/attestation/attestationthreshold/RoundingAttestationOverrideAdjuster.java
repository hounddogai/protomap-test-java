package com.acme.finance.regreport.attestation.attestationthreshold;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingAttestationOverrideAdjuster(double step) implements AttestationOverrideModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(AttestationOverride item, double value) {
        return Numbers.roundTo(value, step);
    }
}
