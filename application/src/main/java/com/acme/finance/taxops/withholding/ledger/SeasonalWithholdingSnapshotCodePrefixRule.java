package com.acme.finance.taxops.withholding.ledger;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record SeasonalWithholdingSnapshotCodePrefixRule(String prefix) implements SeasonalWithholdingSnapshotRule {
    @Override
    public List<String> check(SeasonalWithholdingSnapshot item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
