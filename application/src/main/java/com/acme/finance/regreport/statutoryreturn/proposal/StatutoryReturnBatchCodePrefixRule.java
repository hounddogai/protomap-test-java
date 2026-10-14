package com.acme.finance.regreport.statutoryreturn.proposal;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record StatutoryReturnBatchCodePrefixRule(String prefix) implements StatutoryReturnBatchRule {
    @Override
    public List<String> check(StatutoryReturnBatch item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
