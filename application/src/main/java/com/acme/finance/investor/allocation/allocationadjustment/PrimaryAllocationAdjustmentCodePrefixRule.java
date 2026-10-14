package com.acme.finance.investor.allocation.allocationadjustment;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record PrimaryAllocationAdjustmentCodePrefixRule(String prefix) implements PrimaryAllocationAdjustmentRule {
    @Override
    public List<String> check(PrimaryAllocationAdjustment item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
