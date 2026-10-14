package com.acme.finance.investor.nav.template;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record NavDraftCodePrefixRule(String prefix) implements NavDraftRule {
    @Override
    public List<String> check(NavDraft item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
