package com.acme.finance.regreport.attestation.ledger;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingDefaultAttestationRuleAdjuster(double step) implements DefaultAttestationRuleModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(DefaultAttestationRule item, double value) {
        return Numbers.roundTo(value, step);
    }
}
