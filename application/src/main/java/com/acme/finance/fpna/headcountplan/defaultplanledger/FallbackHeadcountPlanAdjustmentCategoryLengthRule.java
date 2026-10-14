package com.acme.finance.fpna.headcountplan.defaultplanledger;

import java.util.ArrayList;
import java.util.List;

public record FallbackHeadcountPlanAdjustmentCategoryLengthRule(
        int maxLength) implements FallbackHeadcountPlanAdjustmentRule {
    @Override
    public List<String> check(FallbackHeadcountPlanAdjustment item) {
        int size = item.getCategory().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("category is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
