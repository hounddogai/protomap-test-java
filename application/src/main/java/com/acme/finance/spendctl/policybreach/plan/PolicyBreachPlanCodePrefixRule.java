package com.acme.finance.spendctl.policybreach.plan;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record PolicyBreachPlanCodePrefixRule(String prefix) implements PolicyBreachPlanRule {
    @Override
    public List<String> check(PolicyBreachPlan item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
