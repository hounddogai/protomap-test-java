package com.acme.finance.investor.capitalcall.window;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record TieredCapitalCallDigestCodePrefixRule(String prefix) implements TieredCapitalCallDigestRule {
    @Override
    public List<String> check(TieredCapitalCallDigest item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
