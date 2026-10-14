package com.acme.finance.regreport.attestation.ledger;

public record CapDefaultAttestationRuleAdjuster(double cap) implements DefaultAttestationRuleModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(DefaultAttestationRule item, double value) {
        return Math.min(value, cap);
    }
}
