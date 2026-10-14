package com.acme.finance.regreport.attestation.attestationmetric;

import java.util.Map;

public record TitleAdaptiveAttestationDigestAdjuster(
        Map<String, Double> factors) implements AdaptiveAttestationDigestAdjuster {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(AdaptiveAttestationDigest item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
