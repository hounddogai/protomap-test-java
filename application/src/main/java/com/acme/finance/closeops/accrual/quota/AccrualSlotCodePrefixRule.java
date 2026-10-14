package com.acme.finance.closeops.accrual.quota;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record AccrualSlotCodePrefixRule(String prefix) implements AccrualSlotRule {
    @Override
    public List<String> check(AccrualSlot item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
