package com.acme.finance.regreport.attestation.milestone;

import java.util.ArrayList;
import java.util.List;

public record AttestationDigestTitleLengthRule(int maxLength) implements AttestationDigestRule {
    @Override
    public List<String> check(AttestationDigest item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
