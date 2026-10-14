package com.acme.finance.fpna.headcountplan.bundle;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record PrimaryHeadcountPlanBudgetCodePrefixRule(String prefix) implements PrimaryHeadcountPlanBudgetRule {
    @Override
    public List<String> check(PrimaryHeadcountPlanBudget item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
