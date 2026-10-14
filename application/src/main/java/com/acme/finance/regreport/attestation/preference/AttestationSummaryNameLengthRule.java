package com.acme.finance.regreport.attestation.preference;

import java.util.ArrayList;
import java.util.List;

public record AttestationSummaryNameLengthRule(int maxLength) implements AttestationSummaryRule {
    @Override
    public List<String> check(AttestationSummary item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
