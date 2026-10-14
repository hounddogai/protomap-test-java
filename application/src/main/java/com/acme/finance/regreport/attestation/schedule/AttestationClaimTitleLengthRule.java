package com.acme.finance.regreport.attestation.schedule;

import java.util.ArrayList;
import java.util.List;

public record AttestationClaimTitleLengthRule(int maxLength) implements AttestationClaimRule {
    @Override
    public List<String> check(AttestationClaim item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
