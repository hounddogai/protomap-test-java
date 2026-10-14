package com.acme.finance.spendctl.spendlimit.agreement;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record SpendLimitManifestCodePrefixRule(String prefix) implements SpendLimitManifestRule {
    @Override
    public List<String> check(SpendLimitManifest item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
