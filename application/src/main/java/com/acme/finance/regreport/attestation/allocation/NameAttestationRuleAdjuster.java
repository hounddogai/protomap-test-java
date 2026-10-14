package com.acme.finance.regreport.attestation.allocation;

import java.util.Map;

public record NameAttestationRuleAdjuster(Map<String, Double> factors) implements AttestationRuleAdjuster {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(AttestationRule item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
