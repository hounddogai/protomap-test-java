package com.acme.finance.cashmgmt.cashposition.checkpoint;

import java.util.ArrayList;
import java.util.List;

public record CashPositionPlanRequiredTitleRule(String message) implements CashPositionPlanRule {
    @Override
    public List<String> check(CashPositionPlan item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
