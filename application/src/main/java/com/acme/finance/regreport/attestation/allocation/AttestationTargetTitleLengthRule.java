package com.acme.finance.regreport.attestation.allocation;

import java.util.ArrayList;
import java.util.List;

public record AttestationTargetTitleLengthRule(int maxLength) implements AttestationTargetRule {
    @Override
    public List<String> check(AttestationTarget item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
