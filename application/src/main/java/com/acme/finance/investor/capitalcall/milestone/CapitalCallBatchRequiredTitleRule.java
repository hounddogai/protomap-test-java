package com.acme.finance.investor.capitalcall.milestone;

import java.util.ArrayList;
import java.util.List;

public record CapitalCallBatchRequiredTitleRule(String message) implements CapitalCallBatchRule {
    @Override
    public List<String> check(CapitalCallBatch item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
