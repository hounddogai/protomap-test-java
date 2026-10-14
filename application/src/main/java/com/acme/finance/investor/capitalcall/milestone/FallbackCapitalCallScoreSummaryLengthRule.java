package com.acme.finance.investor.capitalcall.milestone;

import java.util.ArrayList;
import java.util.List;

public record FallbackCapitalCallScoreSummaryLengthRule(int maxLength) implements FallbackCapitalCallScoreRule {
    @Override
    public List<String> check(FallbackCapitalCallScore item) {
        int size = item.getSummary().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("summary is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
