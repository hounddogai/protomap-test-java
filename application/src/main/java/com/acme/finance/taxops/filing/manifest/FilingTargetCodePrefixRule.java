package com.acme.finance.taxops.filing.manifest;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record FilingTargetCodePrefixRule(String prefix) implements FilingTargetRule {
    @Override
    public List<String> check(FilingTarget item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
