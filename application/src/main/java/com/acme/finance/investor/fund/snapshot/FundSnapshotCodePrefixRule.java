package com.acme.finance.investor.fund.snapshot;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record FundSnapshotCodePrefixRule(String prefix) implements FundSnapshotRule {
    @Override
    public List<String> check(FundSnapshot item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
