package com.acme.finance.regreport.attestation.tier;

import java.util.Map;

public record CategoryAttestationRequestAdjuster(Map<String, Double> factors) implements AttestationRequestAdjuster {
    @Override
    public String describe() {
        return "by category";
    }

    @Override
    public double adjust(AttestationRequest item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
