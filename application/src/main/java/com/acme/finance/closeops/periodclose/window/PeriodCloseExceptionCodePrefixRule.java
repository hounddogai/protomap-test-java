package com.acme.finance.closeops.periodclose.window;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record PeriodCloseExceptionCodePrefixRule(String prefix) implements PeriodCloseExceptionRule {
    @Override
    public List<String> check(PeriodCloseException item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
