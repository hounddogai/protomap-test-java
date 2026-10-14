package com.acme.finance.fpna.headcountplan.defaultplanledger;

import java.util.ArrayList;
import java.util.List;

public record FallbackHeadcountPlanAdjustmentSourceLengthRule(
        int maxLength) implements FallbackHeadcountPlanAdjustmentRule {
    @Override
    public List<String> check(FallbackHeadcountPlanAdjustment item) {
        int size = item.getSource().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("source is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
