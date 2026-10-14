package com.acme.finance.taxops.filing.tier;

import java.util.ArrayList;
import java.util.List;

public record FilingBatchRequiredTitleRule(String message) implements FilingBatchRule {
    @Override
    public List<String> check(FilingBatch item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
