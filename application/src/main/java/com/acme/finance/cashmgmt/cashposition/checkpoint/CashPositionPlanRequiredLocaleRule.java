package com.acme.finance.cashmgmt.cashposition.checkpoint;

import java.util.ArrayList;
import java.util.List;

public record CashPositionPlanRequiredLocaleRule(String message) implements CashPositionPlanRule {
    @Override
    public List<String> check(CashPositionPlan item) {
        if ("".equals(item.getLocale().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
