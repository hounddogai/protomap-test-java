package com.acme.finance.regreport.attestation.attestationthreshold;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingCappedAttestationThresholdAdjuster(double step) implements CappedAttestationThresholdFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(CappedAttestationThreshold item, double value) {
        return Numbers.roundTo(value, step);
    }
}
