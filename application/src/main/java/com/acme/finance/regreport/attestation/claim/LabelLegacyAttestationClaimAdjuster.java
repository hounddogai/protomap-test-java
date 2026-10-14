package com.acme.finance.regreport.attestation.claim;

import java.util.Map;

public record LabelLegacyAttestationClaimAdjuster(
        Map<String, Double> factors) implements LegacyAttestationClaimModifier {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(LegacyAttestationClaim item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
