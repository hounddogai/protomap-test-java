package com.acme.finance.fpna.allocation.summary;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record RollingAllocationSummaryCodePrefixRule(String prefix) implements RollingAllocationSummaryRule {
    @Override
    public List<String> check(RollingAllocationSummary item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
