package com.acme.finance.regreport.attestation.mapping;

public record MinimumStrictAttestationDraftAdjuster(double minimum) implements StrictAttestationDraftModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(StrictAttestationDraft item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
