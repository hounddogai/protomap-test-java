package com.acme.finance.regreport.attestation.threshold;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingAttestationBundleAdjuster(double step) implements AttestationBundleAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(AttestationBundle item, double value) {
        return Numbers.roundTo(value, step);
    }
}
