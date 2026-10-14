package com.acme.finance.revrec.performanceobligation.window;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record PerformanceObligationManifestCodePrefixRule(String prefix) implements PerformanceObligationManifestRule {
    @Override
    public List<String> check(PerformanceObligationManifest item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
