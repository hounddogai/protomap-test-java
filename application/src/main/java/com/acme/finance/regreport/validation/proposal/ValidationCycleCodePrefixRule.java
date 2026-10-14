package com.acme.finance.regreport.validation.proposal;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record ValidationCycleCodePrefixRule(String prefix) implements ValidationCycleRule {
    @Override
    public List<String> check(ValidationCycle item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
