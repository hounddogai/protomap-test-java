package com.acme.finance.regreport.attestation.baseline;

import java.util.ArrayList;
import java.util.List;

public record AttestationGroupTitleLengthRule(int maxLength) implements AttestationGroupRule {
    @Override
    public List<String> check(AttestationGroup item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
