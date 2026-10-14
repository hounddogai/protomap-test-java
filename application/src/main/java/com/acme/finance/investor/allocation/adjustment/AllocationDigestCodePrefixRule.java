package com.acme.finance.investor.allocation.adjustment;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record AllocationDigestCodePrefixRule(String prefix) implements AllocationDigestRule {
    @Override
    public List<String> check(AllocationDigest item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
