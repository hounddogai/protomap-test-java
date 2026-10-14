package com.acme.finance.regreport.attestation.claim;

import java.util.ArrayList;
import java.util.List;

public record DefaultAttestationScoreTitleLengthRule(int maxLength) implements DefaultAttestationScoreRule {
    @Override
    public List<String> check(DefaultAttestationScore item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
