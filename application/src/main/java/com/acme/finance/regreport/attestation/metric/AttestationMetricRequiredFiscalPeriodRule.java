package com.acme.finance.regreport.attestation.metric;

import java.util.ArrayList;
import java.util.List;

public record AttestationMetricRequiredFiscalPeriodRule(String message) implements AttestationMetricRule {
    @Override
    public List<String> check(AttestationMetric item) {
        if ("".equals(item.getFiscalPeriod().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
