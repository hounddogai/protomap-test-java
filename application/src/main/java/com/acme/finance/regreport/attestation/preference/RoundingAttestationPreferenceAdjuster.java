package com.acme.finance.regreport.attestation.preference;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingAttestationPreferenceAdjuster(double step) implements AttestationPreferenceAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(AttestationPreference item, double value) {
        return Numbers.roundTo(value, step);
    }
}
