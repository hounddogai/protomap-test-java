package com.acme.finance.fpna.variance.metric;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record VarianceAllocationCodePrefixRule(String prefix) implements VarianceAllocationRule {
    @Override
    public List<String> check(VarianceAllocation item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
