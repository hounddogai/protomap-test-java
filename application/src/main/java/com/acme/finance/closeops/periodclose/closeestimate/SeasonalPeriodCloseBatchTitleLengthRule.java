package com.acme.finance.closeops.periodclose.closeestimate;

import java.util.ArrayList;
import java.util.List;

public record SeasonalPeriodCloseBatchTitleLengthRule(int maxLength) implements SeasonalPeriodCloseBatchRule {
    @Override
    public List<String> check(SeasonalPeriodCloseBatch item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
