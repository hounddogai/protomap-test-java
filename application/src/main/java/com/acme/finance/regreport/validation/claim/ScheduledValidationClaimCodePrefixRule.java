package com.acme.finance.regreport.validation.claim;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record ScheduledValidationClaimCodePrefixRule(String prefix) implements ScheduledValidationClaimRule {
    @Override
    public List<String> check(ScheduledValidationClaim item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
