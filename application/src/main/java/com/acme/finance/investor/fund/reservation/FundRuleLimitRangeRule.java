package com.acme.finance.investor.fund.reservation;

import java.util.ArrayList;
import java.util.List;

public record FundRuleLimitRangeRule(int min, int max) implements FundRuleRule {
    @Override
    public List<String> check(FundRule item) {
        int value = item.getLimit();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("limit %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
