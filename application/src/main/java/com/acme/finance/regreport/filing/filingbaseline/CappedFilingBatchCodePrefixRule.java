package com.acme.finance.regreport.filing.filingbaseline;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record CappedFilingBatchCodePrefixRule(String prefix) implements CappedFilingBatchRule {
    @Override
    public List<String> check(CappedFilingBatch item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
