package com.acme.finance.taxops.nexus.ledger;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record GlobalNexusAdjustmentCodePrefixRule(String prefix) implements GlobalNexusAdjustmentRule {
    @Override
    public List<String> check(GlobalNexusAdjustment item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
