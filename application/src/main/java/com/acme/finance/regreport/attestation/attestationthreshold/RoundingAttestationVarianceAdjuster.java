package com.acme.finance.regreport.attestation.attestationthreshold;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingAttestationVarianceAdjuster(double step) implements AttestationVarianceModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(AttestationVariance item, double value) {
        return Numbers.roundTo(value, step);
    }
}
