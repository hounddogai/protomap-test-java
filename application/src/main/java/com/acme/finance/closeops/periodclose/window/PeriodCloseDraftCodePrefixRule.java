package com.acme.finance.closeops.periodclose.window;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record PeriodCloseDraftCodePrefixRule(String prefix) implements PeriodCloseDraftRule {
    @Override
    public List<String> check(PeriodCloseDraft item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
