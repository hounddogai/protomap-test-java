package com.acme.finance.investor.capitalcall.milestone;

import java.util.ArrayList;
import java.util.List;

public record FallbackCapitalCallScoreRequiredLabelRule(String message) implements FallbackCapitalCallScoreRule {
    @Override
    public List<String> check(FallbackCapitalCallScore item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
