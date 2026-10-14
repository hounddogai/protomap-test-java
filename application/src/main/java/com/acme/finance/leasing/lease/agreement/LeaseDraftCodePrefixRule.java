package com.acme.finance.leasing.lease.agreement;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record LeaseDraftCodePrefixRule(String prefix) implements LeaseDraftRule {
    @Override
    public List<String> check(LeaseDraft item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
