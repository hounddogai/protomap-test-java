package com.acme.finance.fpna.planversion.slot;

import java.util.ArrayList;
import java.util.List;

public record LenientPlanVersionAdjustmentTitleLengthRule(int maxLength) implements LenientPlanVersionAdjustmentRule {
    @Override
    public List<String> check(LenientPlanVersionAdjustment item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
