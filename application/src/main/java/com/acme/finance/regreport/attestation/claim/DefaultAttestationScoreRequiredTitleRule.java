package com.acme.finance.regreport.attestation.claim;

import java.util.ArrayList;
import java.util.List;

public record DefaultAttestationScoreRequiredTitleRule(String message) implements DefaultAttestationScoreRule {
    @Override
    public List<String> check(DefaultAttestationScore item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
