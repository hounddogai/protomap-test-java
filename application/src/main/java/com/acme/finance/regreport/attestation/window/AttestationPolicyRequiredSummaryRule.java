package com.acme.finance.regreport.attestation.window;

import java.util.ArrayList;
import java.util.List;

public record AttestationPolicyRequiredSummaryRule(String message) implements AttestationPolicyRule {
    @Override
    public List<String> check(AttestationPolicy item) {
        if ("".equals(item.getSummary().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
