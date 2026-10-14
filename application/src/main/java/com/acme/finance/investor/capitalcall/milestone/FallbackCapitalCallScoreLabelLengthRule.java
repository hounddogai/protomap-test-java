package com.acme.finance.investor.capitalcall.milestone;

import java.util.ArrayList;
import java.util.List;

public record FallbackCapitalCallScoreLabelLengthRule(int maxLength) implements FallbackCapitalCallScoreRule {
    @Override
    public List<String> check(FallbackCapitalCallScore item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
