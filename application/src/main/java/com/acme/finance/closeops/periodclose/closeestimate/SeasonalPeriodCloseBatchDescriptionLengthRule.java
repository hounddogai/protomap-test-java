package com.acme.finance.closeops.periodclose.closeestimate;

import java.util.ArrayList;
import java.util.List;

public record SeasonalPeriodCloseBatchDescriptionLengthRule(int maxLength) implements SeasonalPeriodCloseBatchRule {
    @Override
    public List<String> check(SeasonalPeriodCloseBatch item) {
        int size = item.getDescription().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("description is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
