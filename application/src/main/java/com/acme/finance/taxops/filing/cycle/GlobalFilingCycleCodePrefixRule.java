package com.acme.finance.taxops.filing.cycle;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record GlobalFilingCycleCodePrefixRule(String prefix) implements GlobalFilingCycleRule {
    @Override
    public List<String> check(GlobalFilingCycle item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
