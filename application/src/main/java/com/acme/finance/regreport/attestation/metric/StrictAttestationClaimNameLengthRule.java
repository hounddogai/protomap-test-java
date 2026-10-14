package com.acme.finance.regreport.attestation.metric;

import java.util.ArrayList;
import java.util.List;

public record StrictAttestationClaimNameLengthRule(int maxLength) implements StrictAttestationClaimRule {
    @Override
    public List<String> check(StrictAttestationClaim item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
