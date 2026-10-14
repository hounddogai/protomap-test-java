package com.acme.finance.regreport.attestation.attestationmetric;

import java.util.ArrayList;
import java.util.List;

public record BatchedAttestationMetricRequiredLabelRule(String message) implements BatchedAttestationMetricRule {
    @Override
    public List<String> check(BatchedAttestationMetric item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
