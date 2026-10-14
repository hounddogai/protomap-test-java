package com.acme.finance.regreport.attestation.attestationmetric;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveAttestationDigestRequiredCodeRule(String message) implements AdaptiveAttestationDigestRule {
    @Override
    public List<String> check(AdaptiveAttestationDigest item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
