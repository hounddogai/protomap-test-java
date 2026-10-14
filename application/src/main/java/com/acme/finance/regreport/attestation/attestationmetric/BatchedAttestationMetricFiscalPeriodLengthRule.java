package com.acme.finance.regreport.attestation.attestationmetric;

import java.util.ArrayList;
import java.util.List;

public record BatchedAttestationMetricFiscalPeriodLengthRule(int maxLength) implements BatchedAttestationMetricRule {
    @Override
    public List<String> check(BatchedAttestationMetric item) {
        int size = item.getFiscalPeriod().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("fiscal period is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
