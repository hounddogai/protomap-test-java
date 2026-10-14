package com.acme.finance.fpna.allocation.variance;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record WeightedAllocationLedgerCodePrefixRule(String prefix) implements WeightedAllocationLedgerRule {
    @Override
    public List<String> check(WeightedAllocationLedger item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
