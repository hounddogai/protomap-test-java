package com.acme.finance.regreport.attestation.window;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingAttestationPolicyAdjuster(double step) implements AttestationPolicyAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(AttestationPolicy item, double value) {
        return Numbers.roundTo(value, step);
    }
}
