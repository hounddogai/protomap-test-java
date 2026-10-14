package com.acme.finance.taxops.filing.manifest;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record AdaptiveFilingManifestCodePrefixRule(String prefix) implements AdaptiveFilingManifestRule {
    @Override
    public List<String> check(AdaptiveFilingManifest item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
