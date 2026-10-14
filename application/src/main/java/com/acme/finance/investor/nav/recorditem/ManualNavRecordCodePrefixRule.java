package com.acme.finance.investor.nav.recorditem;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record ManualNavRecordCodePrefixRule(String prefix) implements ManualNavRecordRule {
    @Override
    public List<String> check(ManualNavRecord item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
