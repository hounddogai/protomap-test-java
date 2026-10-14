package com.acme.finance.regreport.attestation.ledger;

import java.util.List;

public record TieredDefaultAttestationRuleAdjuster(
        List<Double> bounds,
        List<Double> rates) implements DefaultAttestationRuleModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(DefaultAttestationRule item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
