package com.acme.finance.regreport.attestation.cycle;

import java.util.Map;

public record LabelPrimaryAttestationTargetAdjuster(
        Map<String, Double> factors) implements PrimaryAttestationTargetModifier {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(PrimaryAttestationTarget item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
