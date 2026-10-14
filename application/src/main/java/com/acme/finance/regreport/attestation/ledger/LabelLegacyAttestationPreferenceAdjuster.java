package com.acme.finance.regreport.attestation.ledger;

import java.util.Map;

public record LabelLegacyAttestationPreferenceAdjuster(
        Map<String, Double> factors) implements LegacyAttestationPreferenceAdjuster {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(LegacyAttestationPreference item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
