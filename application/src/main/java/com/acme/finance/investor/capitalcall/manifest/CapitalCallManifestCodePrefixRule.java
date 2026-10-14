package com.acme.finance.investor.capitalcall.manifest;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record CapitalCallManifestCodePrefixRule(String prefix) implements CapitalCallManifestRule {
    @Override
    public List<String> check(CapitalCallManifest item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
