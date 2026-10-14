package com.acme.finance.fpna.headcountplan.baseline;

import java.util.ArrayList;
import java.util.List;

public record HeadcountPlanBaselineStartsAtRangeRule(int min, int max) implements HeadcountPlanBaselineRule {
    @Override
    public List<String> check(HeadcountPlanBaseline item) {
        int value = item.getStartsAt();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("starts at %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
