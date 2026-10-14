package com.acme.finance.taxops.taxreturn.plan;

import java.util.ArrayList;
import java.util.List;

public record TaxReturnPlanRequiredTitleRule(String message) implements TaxReturnPlanRule {
    @Override
    public List<String> check(TaxReturnPlan item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
