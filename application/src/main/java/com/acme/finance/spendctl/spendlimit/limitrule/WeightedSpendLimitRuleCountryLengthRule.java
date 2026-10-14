package com.acme.finance.spendctl.spendlimit.limitrule;

import java.util.ArrayList;
import java.util.List;

public record WeightedSpendLimitRuleCountryLengthRule(int maxLength) implements WeightedSpendLimitRuleRule {
    @Override
    public List<String> check(WeightedSpendLimitRule item) {
        int size = item.getCountry().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("country is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
