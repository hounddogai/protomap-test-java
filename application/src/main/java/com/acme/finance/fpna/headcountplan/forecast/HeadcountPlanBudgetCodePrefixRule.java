package com.acme.finance.fpna.headcountplan.forecast;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record HeadcountPlanBudgetCodePrefixRule(String prefix) implements HeadcountPlanBudgetRule {
    @Override
    public List<String> check(HeadcountPlanBudget item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
