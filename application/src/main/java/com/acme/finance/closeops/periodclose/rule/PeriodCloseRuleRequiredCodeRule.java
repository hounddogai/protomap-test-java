package com.acme.finance.closeops.periodclose.rule;

import java.util.ArrayList;
import java.util.List;

public record PeriodCloseRuleRequiredCodeRule(String message) implements PeriodCloseRuleRule {
    @Override
    public List<String> check(PeriodCloseRule item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
