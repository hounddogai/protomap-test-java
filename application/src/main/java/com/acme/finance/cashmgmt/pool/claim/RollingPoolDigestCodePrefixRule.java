package com.acme.finance.cashmgmt.pool.claim;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record RollingPoolDigestCodePrefixRule(String prefix) implements RollingPoolDigestRule {
    @Override
    public List<String> check(RollingPoolDigest item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
