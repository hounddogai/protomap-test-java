package com.acme.finance.regreport.attestation.attestationmetric;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveAttestationDigestRequiredTitleRule(String message) implements AdaptiveAttestationDigestRule {
    @Override
    public List<String> check(AdaptiveAttestationDigest item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
