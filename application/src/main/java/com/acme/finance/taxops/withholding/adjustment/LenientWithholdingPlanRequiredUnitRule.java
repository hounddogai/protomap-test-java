package com.acme.finance.taxops.withholding.adjustment;

import java.util.ArrayList;
import java.util.List;

public record LenientWithholdingPlanRequiredUnitRule(String message) implements LenientWithholdingPlanRule {
    @Override
    public List<String> check(LenientWithholdingPlan item) {
        if ("".equals(item.getUnit().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
