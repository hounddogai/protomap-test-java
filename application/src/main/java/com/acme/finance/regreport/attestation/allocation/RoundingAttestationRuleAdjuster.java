package com.acme.finance.regreport.attestation.allocation;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingAttestationRuleAdjuster(double step) implements AttestationRuleAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(AttestationRule item, double value) {
        return Numbers.roundTo(value, step);
    }
}
