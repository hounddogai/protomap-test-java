package com.acme.finance.regreport.attestation.tier;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingAttestationTierAdjuster(double step) implements AttestationTierAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(AttestationTier item, double value) {
        return Numbers.roundTo(value, step);
    }
}
