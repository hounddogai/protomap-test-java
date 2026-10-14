package com.acme.finance.regreport.attestation.baseline;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingAdaptiveAttestationEntryAdjuster(double step) implements AdaptiveAttestationEntryFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(AdaptiveAttestationEntry item, double value) {
        return Numbers.roundTo(value, step);
    }
}
