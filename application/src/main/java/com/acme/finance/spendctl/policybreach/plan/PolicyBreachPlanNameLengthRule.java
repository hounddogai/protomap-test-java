package com.acme.finance.spendctl.policybreach.plan;

import java.util.ArrayList;
import java.util.List;

public record PolicyBreachPlanNameLengthRule(int maxLength) implements PolicyBreachPlanRule {
    @Override
    public List<String> check(PolicyBreachPlan item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
