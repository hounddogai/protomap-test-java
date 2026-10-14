package com.acme.finance.fpna.headcountplan.draft;

import java.util.ArrayList;
import java.util.List;

public record LenientHeadcountPlanSummaryFloorValueRangeRule(
        double min,
        double max) implements LenientHeadcountPlanSummaryRule {
    @Override
    public List<String> check(LenientHeadcountPlanSummary item) {
        double value = item.getFloorValue();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("floor value %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
