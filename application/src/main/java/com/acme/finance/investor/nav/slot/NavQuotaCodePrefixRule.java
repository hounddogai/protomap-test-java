package com.acme.finance.investor.nav.slot;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record NavQuotaCodePrefixRule(String prefix) implements NavQuotaRule {
    @Override
    public List<String> check(NavQuota item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
