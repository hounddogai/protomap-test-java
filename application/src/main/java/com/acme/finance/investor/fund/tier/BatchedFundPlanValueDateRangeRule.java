package com.acme.finance.investor.fund.tier;

import java.util.ArrayList;
import java.util.List;

public record BatchedFundPlanValueDateRangeRule(int min, int max) implements BatchedFundPlanRule {
    @Override
    public List<String> check(BatchedFundPlan item) {
        int value = item.getValueDate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("value date %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
