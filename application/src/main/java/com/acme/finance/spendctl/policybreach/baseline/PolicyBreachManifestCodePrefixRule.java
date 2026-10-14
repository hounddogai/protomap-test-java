package com.acme.finance.spendctl.policybreach.baseline;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record PolicyBreachManifestCodePrefixRule(String prefix) implements PolicyBreachManifestRule {
    @Override
    public List<String> check(PolicyBreachManifest item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
