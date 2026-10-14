package com.acme.finance.regreport.attestation.metric;

import java.util.ArrayList;
import java.util.List;

public record AttestationScoreRequiredTitleRule(String message) implements AttestationScoreRule {
    @Override
    public List<String> check(AttestationScore item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
