package com.acme.finance.fpna.headcountplan.claim;

import java.util.ArrayList;
import java.util.List;

public record DefaultHeadcountPlanClaimMarginRangeRule(
        double min,
        double max) implements DefaultHeadcountPlanClaimRule {
    @Override
    public List<String> check(DefaultHeadcountPlanClaim item) {
        double value = item.getMargin();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("margin %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
