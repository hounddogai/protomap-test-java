package com.acme.finance.fpna.driver.snapshot;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record PendingDriverManifestCodePrefixRule(String prefix) implements PendingDriverManifestRule {
    @Override
    public List<String> check(PendingDriverManifest item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
