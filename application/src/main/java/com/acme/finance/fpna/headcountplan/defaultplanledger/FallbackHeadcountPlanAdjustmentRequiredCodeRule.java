package com.acme.finance.fpna.headcountplan.defaultplanledger;

import java.util.ArrayList;
import java.util.List;

public record FallbackHeadcountPlanAdjustmentRequiredCodeRule(
        String message) implements FallbackHeadcountPlanAdjustmentRule {
    @Override
    public List<String> check(FallbackHeadcountPlanAdjustment item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
