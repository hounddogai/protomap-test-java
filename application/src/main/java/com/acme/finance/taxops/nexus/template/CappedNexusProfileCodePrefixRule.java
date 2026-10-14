package com.acme.finance.taxops.nexus.template;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record CappedNexusProfileCodePrefixRule(String prefix) implements CappedNexusProfileRule {
    @Override
    public List<String> check(CappedNexusProfile item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
