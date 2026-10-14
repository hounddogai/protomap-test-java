package com.acme.finance.taxops.taxlot.plan;

import java.util.ArrayList;
import java.util.List;

public record TaxLotPlanRequiredCodeRule(String message) implements TaxLotPlanRule {
    @Override
    public List<String> check(TaxLotPlan item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
