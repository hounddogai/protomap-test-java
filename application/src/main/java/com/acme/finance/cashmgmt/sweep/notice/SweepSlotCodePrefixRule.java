package com.acme.finance.cashmgmt.sweep.notice;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record SweepSlotCodePrefixRule(String prefix) implements SweepSlotRule {
    @Override
    public List<String> check(SweepSlot item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
