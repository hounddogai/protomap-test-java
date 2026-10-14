package com.acme.finance.spendctl.spendlimit.limitrule;

import java.util.ArrayList;
import java.util.List;

public record WeightedSpendLimitRuleRequiredLabelRule(String message) implements WeightedSpendLimitRuleRule {
    @Override
    public List<String> check(WeightedSpendLimitRule item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
