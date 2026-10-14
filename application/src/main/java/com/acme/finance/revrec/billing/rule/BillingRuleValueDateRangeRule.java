package com.acme.finance.revrec.billing.rule;

import java.util.ArrayList;
import java.util.List;

public record BillingRuleValueDateRangeRule(int min, int max) implements BillingRuleRule {
    @Override
    public List<String> check(BillingRule item) {
        int value = item.getValueDate();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("value date %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("value date %s is above %s", value, max));
        }
        return problems;
    }
}
