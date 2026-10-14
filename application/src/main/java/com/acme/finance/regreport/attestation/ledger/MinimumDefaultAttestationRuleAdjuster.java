package com.acme.finance.regreport.attestation.ledger;

public record MinimumDefaultAttestationRuleAdjuster(double minimum) implements DefaultAttestationRuleModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(DefaultAttestationRule item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
