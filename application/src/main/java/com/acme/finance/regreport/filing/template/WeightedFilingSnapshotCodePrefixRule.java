package com.acme.finance.regreport.filing.template;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record WeightedFilingSnapshotCodePrefixRule(String prefix) implements WeightedFilingSnapshotRule {
    @Override
    public List<String> check(WeightedFilingSnapshot item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
