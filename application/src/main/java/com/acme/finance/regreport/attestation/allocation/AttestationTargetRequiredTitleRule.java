package com.acme.finance.regreport.attestation.allocation;

import java.util.ArrayList;
import java.util.List;

public record AttestationTargetRequiredTitleRule(String message) implements AttestationTargetRule {
    @Override
    public List<String> check(AttestationTarget item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
