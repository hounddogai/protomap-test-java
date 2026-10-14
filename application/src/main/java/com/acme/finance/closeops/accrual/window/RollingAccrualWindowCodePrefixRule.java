package com.acme.finance.closeops.accrual.window;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record RollingAccrualWindowCodePrefixRule(String prefix) implements RollingAccrualWindowRule {
    @Override
    public List<String> check(RollingAccrualWindow item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
