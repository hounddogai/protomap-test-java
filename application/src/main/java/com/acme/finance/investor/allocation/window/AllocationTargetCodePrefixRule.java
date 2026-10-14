package com.acme.finance.investor.allocation.window;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record AllocationTargetCodePrefixRule(String prefix) implements AllocationTargetRule {
    @Override
    public List<String> check(AllocationTarget item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
