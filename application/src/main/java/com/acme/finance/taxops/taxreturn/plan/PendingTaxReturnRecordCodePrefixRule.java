package com.acme.finance.taxops.taxreturn.plan;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record PendingTaxReturnRecordCodePrefixRule(String prefix) implements PendingTaxReturnRecordRule {
    @Override
    public List<String> check(PendingTaxReturnRecord item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
