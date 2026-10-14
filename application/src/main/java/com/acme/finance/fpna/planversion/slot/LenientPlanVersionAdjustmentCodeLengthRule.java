package com.acme.finance.fpna.planversion.slot;

import java.util.ArrayList;
import java.util.List;

public record LenientPlanVersionAdjustmentCodeLengthRule(int maxLength) implements LenientPlanVersionAdjustmentRule {
    @Override
    public List<String> check(LenientPlanVersionAdjustment item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
