package com.acme.finance.regreport.attestation.attestationmetric;

import java.util.ArrayList;
import java.util.List;

public record BatchedAttestationMetricLabelLengthRule(int maxLength) implements BatchedAttestationMetricRule {
    @Override
    public List<String> check(BatchedAttestationMetric item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
