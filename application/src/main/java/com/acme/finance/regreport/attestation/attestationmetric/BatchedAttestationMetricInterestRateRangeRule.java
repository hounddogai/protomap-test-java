package com.acme.finance.regreport.attestation.attestationmetric;

import java.util.ArrayList;
import java.util.List;

public record BatchedAttestationMetricInterestRateRangeRule(
        double min,
        double max) implements BatchedAttestationMetricRule {
    @Override
    public List<String> check(BatchedAttestationMetric item) {
        double value = item.getInterestRate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("interest rate %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
