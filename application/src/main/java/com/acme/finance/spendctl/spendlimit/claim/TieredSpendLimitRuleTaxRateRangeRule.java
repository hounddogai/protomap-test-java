package com.acme.finance.spendctl.spendlimit.claim;

import java.util.ArrayList;
import java.util.List;

public record TieredSpendLimitRuleTaxRateRangeRule(double min, double max) implements TieredSpendLimitRuleRule {
    @Override
    public List<String> check(TieredSpendLimitRule item) {
        double value = item.getTaxRate();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("tax rate %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("tax rate %s is above %s", value, max));
        }
        return problems;
    }
}
