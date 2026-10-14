package com.acme.finance.closeops.elimination.segment;

import java.util.ArrayList;
import java.util.List;

public record CappedEliminationPlanRequiredCurrencyRule(String message) implements CappedEliminationPlanRule {
    @Override
    public List<String> check(CappedEliminationPlan item) {
        if ("".equals(item.getCurrency().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
