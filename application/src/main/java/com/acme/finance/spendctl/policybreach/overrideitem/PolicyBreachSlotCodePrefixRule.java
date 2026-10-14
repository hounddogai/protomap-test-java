package com.acme.finance.spendctl.policybreach.overrideitem;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record PolicyBreachSlotCodePrefixRule(String prefix) implements PolicyBreachSlotRule {
    @Override
    public List<String> check(PolicyBreachSlot item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
