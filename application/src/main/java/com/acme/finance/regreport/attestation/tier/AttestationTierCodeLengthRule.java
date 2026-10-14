package com.acme.finance.regreport.attestation.tier;

import java.util.ArrayList;
import java.util.List;

public record AttestationTierCodeLengthRule(int maxLength) implements AttestationTierRule {
    @Override
    public List<String> check(AttestationTier item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
