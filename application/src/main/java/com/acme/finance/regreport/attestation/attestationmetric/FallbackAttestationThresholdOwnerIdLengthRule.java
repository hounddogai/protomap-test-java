package com.acme.finance.regreport.attestation.attestationmetric;

import java.util.ArrayList;
import java.util.List;

public record FallbackAttestationThresholdOwnerIdLengthRule(int maxLength) implements FallbackAttestationThresholdRule {
    @Override
    public List<String> check(FallbackAttestationThreshold item) {
        int size = item.getOwnerId().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("owner id is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
