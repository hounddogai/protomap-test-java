package com.acme.finance.taxops.filing.filingadjustment;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record GlobalFilingAdjustmentCodePrefixRule(String prefix) implements GlobalFilingAdjustmentRule {
    @Override
    public List<String> check(GlobalFilingAdjustment item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
