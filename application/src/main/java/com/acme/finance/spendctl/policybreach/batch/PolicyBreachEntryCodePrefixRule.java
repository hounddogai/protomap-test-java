package com.acme.finance.spendctl.policybreach.batch;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record PolicyBreachEntryCodePrefixRule(String prefix) implements PolicyBreachEntryRule {
    @Override
    public List<String> check(PolicyBreachEntry item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
