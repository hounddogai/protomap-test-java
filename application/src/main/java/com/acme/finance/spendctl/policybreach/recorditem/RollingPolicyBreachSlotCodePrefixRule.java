package com.acme.finance.spendctl.policybreach.recorditem;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record RollingPolicyBreachSlotCodePrefixRule(String prefix) implements RollingPolicyBreachSlotRule {
    @Override
    public List<String> check(RollingPolicyBreachSlot item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
