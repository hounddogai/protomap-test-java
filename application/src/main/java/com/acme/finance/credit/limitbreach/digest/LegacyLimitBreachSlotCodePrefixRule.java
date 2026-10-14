package com.acme.finance.credit.limitbreach.digest;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record LegacyLimitBreachSlotCodePrefixRule(String prefix) implements LegacyLimitBreachSlotRule {
    @Override
    public List<String> check(LegacyLimitBreachSlot item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
