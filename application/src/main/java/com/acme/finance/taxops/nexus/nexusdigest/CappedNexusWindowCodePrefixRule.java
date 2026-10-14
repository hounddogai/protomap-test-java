package com.acme.finance.taxops.nexus.nexusdigest;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record CappedNexusWindowCodePrefixRule(String prefix) implements CappedNexusWindowRule {
    @Override
    public List<String> check(CappedNexusWindow item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
