package com.acme.finance.taxops.filing.filingmanifest;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record GlobalFilingBatchCodePrefixRule(String prefix) implements GlobalFilingBatchRule {
    @Override
    public List<String> check(GlobalFilingBatch item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
