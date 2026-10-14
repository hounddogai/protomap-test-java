package com.acme.finance.fpna.planversion.adjustment;

import java.util.ArrayList;
import java.util.List;

public record PlanVersionAdjustmentDescriptionLengthRule(int maxLength) implements PlanVersionAdjustmentRule {
    @Override
    public List<String> check(PlanVersionAdjustment item) {
        int size = item.getDescription().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("description is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
