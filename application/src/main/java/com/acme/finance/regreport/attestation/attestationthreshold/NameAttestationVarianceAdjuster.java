package com.acme.finance.regreport.attestation.attestationthreshold;

import java.util.Map;

public record NameAttestationVarianceAdjuster(Map<String, Double> factors) implements AttestationVarianceModifier {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(AttestationVariance item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
