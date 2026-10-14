package com.acme.finance.fpna.driver.tier;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record DriverManifestCodePrefixRule(String prefix) implements DriverManifestRule {
    @Override
    public List<String> check(DriverManifest item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
