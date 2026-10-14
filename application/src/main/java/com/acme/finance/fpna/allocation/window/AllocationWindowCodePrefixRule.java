package com.acme.finance.fpna.allocation.window;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record AllocationWindowCodePrefixRule(String prefix) implements AllocationWindowRule {
    @Override
    public List<String> check(AllocationWindow item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
