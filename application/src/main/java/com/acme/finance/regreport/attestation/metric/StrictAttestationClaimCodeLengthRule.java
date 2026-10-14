package com.acme.finance.regreport.attestation.metric;

import java.util.ArrayList;
import java.util.List;

public record StrictAttestationClaimCodeLengthRule(int maxLength) implements StrictAttestationClaimRule {
    @Override
    public List<String> check(StrictAttestationClaim item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
