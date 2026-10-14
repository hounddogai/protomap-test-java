package com.acme.finance.regreport.attestation.metric;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record AttestationMetricCodePrefixRule(String prefix) implements AttestationMetricRule {
    @Override
    public List<String> check(AttestationMetric item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
