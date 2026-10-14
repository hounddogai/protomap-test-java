package com.acme.finance.regreport.attestation.claim;

import java.util.ArrayList;
import java.util.List;

public record LegacyAttestationClaimNameLengthRule(int maxLength) implements LegacyAttestationClaimRule {
    @Override
    public List<String> check(LegacyAttestationClaim item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
