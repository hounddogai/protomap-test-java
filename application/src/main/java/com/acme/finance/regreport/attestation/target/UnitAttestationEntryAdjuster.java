package com.acme.finance.regreport.attestation.target;

import java.util.Map;

public record UnitAttestationEntryAdjuster(Map<String, Double> factors) implements AttestationEntryStep {
    @Override
    public String describe() {
        return "by unit";
    }

    @Override
    public double adjust(AttestationEntry item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
