package com.acme.finance.fpna.planversion.slot;

import java.util.ArrayList;
import java.util.List;

public record LenientPlanVersionAdjustmentRequiredCostCenterRule(
        String message) implements LenientPlanVersionAdjustmentRule {
    @Override
    public List<String> check(LenientPlanVersionAdjustment item) {
        if ("".equals(item.getCostCenter().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
