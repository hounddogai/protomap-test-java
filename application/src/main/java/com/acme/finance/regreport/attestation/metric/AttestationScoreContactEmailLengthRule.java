package com.acme.finance.regreport.attestation.metric;

import java.util.ArrayList;
import java.util.List;

public record AttestationScoreContactEmailLengthRule(int maxLength) implements AttestationScoreRule {
    @Override
    public List<String> check(AttestationScore item) {
        int size = item.getContactEmail().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("contact email is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
