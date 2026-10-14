package com.acme.finance.taxops.taxreturn.score;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record TaxReturnSnapshotCodePrefixRule(String prefix) implements TaxReturnSnapshotRule {
    @Override
    public List<String> check(TaxReturnSnapshot item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
