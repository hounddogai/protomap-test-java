package com.acme.finance.taxops.nexus.recorditem;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record ManualNexusRecordCodePrefixRule(String prefix) implements ManualNexusRecordRule {
    @Override
    public List<String> check(ManualNexusRecord item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
