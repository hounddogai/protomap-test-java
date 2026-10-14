package com.acme.finance.credit.covenant.rollup;

import java.util.ArrayList;
import java.util.List;

public record CovenantPlanRequiredCodeRule(String message) implements CovenantPlanRule {
    @Override
    public List<String> check(CovenantPlan item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
