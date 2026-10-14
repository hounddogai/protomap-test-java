package com.acme.finance.regreport.validation.profile;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record ValidationAssignmentCodePrefixRule(String prefix) implements ValidationAssignmentRule {
    @Override
    public List<String> check(ValidationAssignment item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
