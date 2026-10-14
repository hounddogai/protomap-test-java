package com.acme.finance.revrec.billing.rule;

import java.util.ArrayList;
import java.util.List;

public record BillingRulePrincipalRangeRule(double min, double max) implements BillingRuleRule {
    @Override
    public List<String> check(BillingRule item) {
        double value = item.getPrincipal();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("principal %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("principal %s is above %s", value, max));
        }
        return problems;
    }
}
