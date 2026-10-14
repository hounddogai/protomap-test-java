package com.acme.finance.closeops.accrual.slot;

import java.util.ArrayList;
import java.util.List;

public record RegionalAccrualPlanRequiredTitleRule(String message) implements RegionalAccrualPlanRule {
    @Override
    public List<String> check(RegionalAccrualPlan item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
