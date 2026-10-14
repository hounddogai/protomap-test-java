package com.acme.finance.regreport.attestation.ledger;

import java.util.Map;

public record RegionDefaultAttestationRuleAdjuster(
        Map<String, Double> factors) implements DefaultAttestationRuleModifier {
    @Override
    public String describe() {
        return "by region";
    }

    @Override
    public double adjust(DefaultAttestationRule item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
