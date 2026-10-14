package com.acme.finance.regreport.attestation.milestone;

import java.util.ArrayList;
import java.util.List;

public record AttestationDigestRequiredExternalRefRule(String message) implements AttestationDigestRule {
    @Override
    public List<String> check(AttestationDigest item) {
        if ("".equals(item.getExternalRef().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
