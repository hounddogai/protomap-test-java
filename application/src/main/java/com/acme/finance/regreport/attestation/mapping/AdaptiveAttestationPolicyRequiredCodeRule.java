package com.acme.finance.regreport.attestation.mapping;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveAttestationPolicyRequiredCodeRule(String message) implements AdaptiveAttestationPolicyRule {
    @Override
    public List<String> check(AdaptiveAttestationPolicy item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
