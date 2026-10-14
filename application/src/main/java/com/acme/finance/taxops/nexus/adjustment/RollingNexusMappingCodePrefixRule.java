package com.acme.finance.taxops.nexus.adjustment;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record RollingNexusMappingCodePrefixRule(String prefix) implements RollingNexusMappingRule {
    @Override
    public List<String> check(RollingNexusMapping item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
