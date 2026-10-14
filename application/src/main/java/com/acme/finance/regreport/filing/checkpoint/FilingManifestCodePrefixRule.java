package com.acme.finance.regreport.filing.checkpoint;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record FilingManifestCodePrefixRule(String prefix) implements FilingManifestRule {
    @Override
    public List<String> check(FilingManifest item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
