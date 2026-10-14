package com.acme.finance.regreport.attestation.preference;

import java.util.ArrayList;
import java.util.List;

public record AttestationSummaryRequiredCodeRule(String message) implements AttestationSummaryRule {
    @Override
    public List<String> check(AttestationSummary item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
