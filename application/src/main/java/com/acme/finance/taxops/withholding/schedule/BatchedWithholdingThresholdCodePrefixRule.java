package com.acme.finance.taxops.withholding.schedule;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record BatchedWithholdingThresholdCodePrefixRule(String prefix) implements BatchedWithholdingThresholdRule {
    @Override
    public List<String> check(BatchedWithholdingThreshold item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
