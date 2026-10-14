package com.acme.finance.closeops.elimination.preference;

import java.util.ArrayList;
import java.util.List;

public record FallbackEliminationBatchRequiredCurrencyRule(String message) implements FallbackEliminationBatchRule {
    @Override
    public List<String> check(FallbackEliminationBatch item) {
        if ("".equals(item.getCurrency().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
