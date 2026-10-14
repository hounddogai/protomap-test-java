package com.acme.finance.fpna.allocation.request;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record AllocationRequestCodePrefixRule(String prefix) implements AllocationRequestRule {
    @Override
    public List<String> check(AllocationRequest item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
