package com.acme.finance.taxops.nexus.schedule;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record PendingNexusMappingCodePrefixRule(String prefix) implements PendingNexusMappingRule {
    @Override
    public List<String> check(PendingNexusMapping item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
