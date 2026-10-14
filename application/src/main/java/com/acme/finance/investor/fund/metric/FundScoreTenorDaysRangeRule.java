package com.acme.finance.investor.fund.metric;

import java.util.ArrayList;
import java.util.List;

public record FundScoreTenorDaysRangeRule(int min, int max) implements FundScoreRule {
    @Override
    public List<String> check(FundScore item) {
        int value = item.getTenorDays();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("tenor days %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
