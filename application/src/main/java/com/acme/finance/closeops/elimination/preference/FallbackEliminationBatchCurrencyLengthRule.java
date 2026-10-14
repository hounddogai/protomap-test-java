package com.acme.finance.closeops.elimination.preference;

import java.util.ArrayList;
import java.util.List;

public record FallbackEliminationBatchCurrencyLengthRule(int maxLength) implements FallbackEliminationBatchRule {
    @Override
    public List<String> check(FallbackEliminationBatch item) {
        int size = item.getCurrency().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("currency is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
