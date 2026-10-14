package com.acme.finance.regreport.attestation.milestone;

import java.util.ArrayList;
import java.util.List;

public record AttestationDigestRequiredTitleRule(String message) implements AttestationDigestRule {
    @Override
    public List<String> check(AttestationDigest item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
