package com.acme.finance.taxops.withholding.adjustment;

import java.util.ArrayList;
import java.util.List;

public record LenientWithholdingPlanUnitLengthRule(int maxLength) implements LenientWithholdingPlanRule {
    @Override
    public List<String> check(LenientWithholdingPlan item) {
        int size = item.getUnit().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("unit is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
