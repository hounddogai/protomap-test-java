package com.acme.finance.regreport.attestation.threshold;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record AttestationPlanCodePrefixRule(String prefix) implements AttestationPlanRule {
    @Override
    public List<String> check(AttestationPlan item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
