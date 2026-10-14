package com.acme.finance.regreport.attestation.cycle;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPrimaryAttestationTargetAdjuster(double step) implements PrimaryAttestationTargetModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PrimaryAttestationTarget item, double value) {
        return Numbers.roundTo(value, step);
    }
}
