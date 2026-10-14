package com.acme.finance.closeops.accrual.slot;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record PendingAccrualManifestCodePrefixRule(String prefix) implements PendingAccrualManifestRule {
    @Override
    public List<String> check(PendingAccrualManifest item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
