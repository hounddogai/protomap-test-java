package com.acme.finance.taxops.nexus.budget;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record PendingNexusManifestCodePrefixRule(String prefix) implements PendingNexusManifestRule {
    @Override
    public List<String> check(PendingNexusManifest item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
