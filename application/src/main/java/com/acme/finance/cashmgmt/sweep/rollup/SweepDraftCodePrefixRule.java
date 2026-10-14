package com.acme.finance.cashmgmt.sweep.rollup;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record SweepDraftCodePrefixRule(String prefix) implements SweepDraftRule {
    @Override
    public List<String> check(SweepDraft item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
