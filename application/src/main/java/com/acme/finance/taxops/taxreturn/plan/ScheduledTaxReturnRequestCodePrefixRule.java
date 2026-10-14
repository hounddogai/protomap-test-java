package com.acme.finance.taxops.taxreturn.plan;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record ScheduledTaxReturnRequestCodePrefixRule(String prefix) implements ScheduledTaxReturnRequestRule {
    @Override
    public List<String> check(ScheduledTaxReturnRequest item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
