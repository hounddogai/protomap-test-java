package com.acme.finance.taxops.withholding.forecast;

import java.util.ArrayList;
import java.util.List;

public record WithholdingPlanRequiredCodeRule(String message) implements WithholdingPlanRule {
    @Override
    public List<String> check(WithholdingPlan item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
