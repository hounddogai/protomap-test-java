package com.acme.finance.regreport.attestation.metric;

import java.util.ArrayList;
import java.util.List;

public record AttestationScorePhoneLengthRule(int maxLength) implements AttestationScoreRule {
    @Override
    public List<String> check(AttestationScore item) {
        int size = item.getPhone().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("phone is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
