package com.acme.finance.regreport.attestation.ledger;

public record PercentDefaultAttestationRuleAdjuster(double percent) implements DefaultAttestationRuleModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(DefaultAttestationRule item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
