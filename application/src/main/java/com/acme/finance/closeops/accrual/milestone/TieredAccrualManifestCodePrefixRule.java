package com.acme.finance.closeops.accrual.milestone;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record TieredAccrualManifestCodePrefixRule(String prefix) implements TieredAccrualManifestRule {
    @Override
    public List<String> check(TieredAccrualManifest item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
