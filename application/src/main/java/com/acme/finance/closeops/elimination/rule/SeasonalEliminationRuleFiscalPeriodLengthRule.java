package com.acme.finance.closeops.elimination.rule;

import java.util.ArrayList;
import java.util.List;

public record SeasonalEliminationRuleFiscalPeriodLengthRule(int maxLength) implements SeasonalEliminationRuleRule {
    @Override
    public List<String> check(SeasonalEliminationRule item) {
        int size = item.getFiscalPeriod().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("fiscal period is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
