package com.acme.finance.cashmgmt.cashposition.target;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record CashPositionManifestCodePrefixRule(String prefix) implements CashPositionManifestRule {
    @Override
    public List<String> check(CashPositionManifest item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
