package com.acme.finance.regreport.attestation.attestationmetric;

import java.util.Map;

public record RegionAttestationDraftAdjuster(Map<String, Double> factors) implements AttestationDraftStep {
    @Override
    public String describe() {
        return "by region";
    }

    @Override
    public double adjust(AttestationDraft item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
