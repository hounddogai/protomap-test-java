package com.acme.finance.fpna.planversion.slot;

import java.util.ArrayList;
import java.util.List;

public record LenientPlanVersionAdjustmentCostCenterLengthRule(
        int maxLength) implements LenientPlanVersionAdjustmentRule {
    @Override
    public List<String> check(LenientPlanVersionAdjustment item) {
        int size = item.getCostCenter().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("cost center is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
