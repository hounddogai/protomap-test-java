package com.acme.finance.credit.limitbreach.preference;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record LenientLimitBreachPreferenceCodePrefixRule(String prefix) implements LenientLimitBreachPreferenceRule {
    @Override
    public List<String> check(LenientLimitBreachPreference item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
