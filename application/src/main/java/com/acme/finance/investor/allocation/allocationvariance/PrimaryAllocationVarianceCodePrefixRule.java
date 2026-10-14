package com.acme.finance.investor.allocation.allocationvariance;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record PrimaryAllocationVarianceCodePrefixRule(String prefix) implements PrimaryAllocationVarianceRule {
    @Override
    public List<String> check(PrimaryAllocationVariance item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
