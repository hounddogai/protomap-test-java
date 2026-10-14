package com.acme.finance.regreport.attestation.mapping;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingStrictAttestationDraftAdjuster(double step) implements StrictAttestationDraftModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(StrictAttestationDraft item, double value) {
        return Numbers.roundTo(value, step);
    }
}
