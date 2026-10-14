package com.acme.finance.regreport.attestation.attestationclaim;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingDefaultAttestationClaimAdjuster(double step) implements DefaultAttestationClaimFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(DefaultAttestationClaim item, double value) {
        return Numbers.roundTo(value, step);
    }
}
