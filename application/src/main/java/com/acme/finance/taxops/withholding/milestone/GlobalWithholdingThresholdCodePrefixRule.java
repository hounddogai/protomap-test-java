package com.acme.finance.taxops.withholding.milestone;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record GlobalWithholdingThresholdCodePrefixRule(String prefix) implements GlobalWithholdingThresholdRule {
    @Override
    public List<String> check(GlobalWithholdingThreshold item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
