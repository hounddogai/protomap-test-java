package com.acme.finance.regreport.attestation.schedule;

import java.util.Map;

public record TitleAttestationClaimAdjuster(Map<String, Double> factors) implements AttestationClaimModifier {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(AttestationClaim item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
