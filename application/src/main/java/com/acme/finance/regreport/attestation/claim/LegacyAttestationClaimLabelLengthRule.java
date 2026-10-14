package com.acme.finance.regreport.attestation.claim;

import java.util.ArrayList;
import java.util.List;

public record LegacyAttestationClaimLabelLengthRule(int maxLength) implements LegacyAttestationClaimRule {
    @Override
    public List<String> check(LegacyAttestationClaim item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
