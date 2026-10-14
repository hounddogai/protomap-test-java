package com.acme.finance.spendctl.spendlimit.limitrule;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record BatchedSpendLimitSlotCodePrefixRule(String prefix) implements BatchedSpendLimitSlotRule {
    @Override
    public List<String> check(BatchedSpendLimitSlot item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
