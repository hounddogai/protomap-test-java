package com.acme.finance.regreport.attestation.threshold;

import java.util.ArrayList;
import java.util.List;

public record AttestationThresholdTitleLengthRule(int maxLength) implements AttestationThresholdRule {
    @Override
    public List<String> check(AttestationThreshold item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
