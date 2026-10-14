package com.acme.finance.closeops.periodclose.agreement;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record PeriodCloseManifestCodePrefixRule(String prefix) implements PeriodCloseManifestRule {
    @Override
    public List<String> check(PeriodCloseManifest item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
