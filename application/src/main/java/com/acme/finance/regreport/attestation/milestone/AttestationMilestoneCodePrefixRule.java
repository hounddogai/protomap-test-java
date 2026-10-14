package com.acme.finance.regreport.attestation.milestone;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record AttestationMilestoneCodePrefixRule(String prefix) implements AttestationMilestoneRule {
    @Override
    public List<String> check(AttestationMilestone item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
