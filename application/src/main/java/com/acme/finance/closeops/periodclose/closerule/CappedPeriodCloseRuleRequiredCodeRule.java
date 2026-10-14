package com.acme.finance.closeops.periodclose.closerule;

import java.util.ArrayList;
import java.util.List;

public record CappedPeriodCloseRuleRequiredCodeRule(String message) implements CappedPeriodCloseRuleRule {
    @Override
    public List<String> check(CappedPeriodCloseRule item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
