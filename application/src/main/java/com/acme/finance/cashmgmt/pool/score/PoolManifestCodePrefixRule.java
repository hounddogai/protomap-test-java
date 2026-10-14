package com.acme.finance.cashmgmt.pool.score;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record PoolManifestCodePrefixRule(String prefix) implements PoolManifestRule {
    @Override
    public List<String> check(PoolManifest item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
