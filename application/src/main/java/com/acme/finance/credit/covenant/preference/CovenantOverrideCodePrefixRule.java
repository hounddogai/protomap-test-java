package com.acme.finance.credit.covenant.preference;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record CovenantOverrideCodePrefixRule(String prefix) implements CovenantOverrideRule {
    @Override
    public List<String> check(CovenantOverride item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
