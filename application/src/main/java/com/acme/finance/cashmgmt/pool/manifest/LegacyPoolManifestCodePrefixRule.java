package com.acme.finance.cashmgmt.pool.manifest;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record LegacyPoolManifestCodePrefixRule(String prefix) implements LegacyPoolManifestRule {
    @Override
    public List<String> check(LegacyPoolManifest item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
