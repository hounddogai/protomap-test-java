package com.acme.finance.regreport.attestation.mapping;

public record CapStrictAttestationDraftAdjuster(double cap) implements StrictAttestationDraftModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(StrictAttestationDraft item, double value) {
        return Math.min(value, cap);
    }
}
