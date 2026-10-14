package com.acme.finance.regreport.attestation.tier;

import java.util.ArrayList;
import java.util.List;

public record AttestationTierRequiredTitleRule(String message) implements AttestationTierRule {
    @Override
    public List<String> check(AttestationTier item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
