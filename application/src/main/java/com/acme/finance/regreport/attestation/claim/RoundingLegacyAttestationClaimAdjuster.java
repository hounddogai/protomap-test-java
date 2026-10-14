package com.acme.finance.regreport.attestation.claim;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingLegacyAttestationClaimAdjuster(double step) implements LegacyAttestationClaimModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(LegacyAttestationClaim item, double value) {
        return Numbers.roundTo(value, step);
    }
}
