package com.acme.finance.closeops.periodclose.closeestimate;

import java.util.ArrayList;
import java.util.List;

public record SeasonalPeriodCloseBatchCodeLengthRule(int maxLength) implements SeasonalPeriodCloseBatchRule {
    @Override
    public List<String> check(SeasonalPeriodCloseBatch item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
