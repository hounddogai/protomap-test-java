package com.acme.finance.fpna.headcountplan.adjustment;

import java.util.ArrayList;
import java.util.List;

public record HeadcountPlanAssignmentRatioRangeRule(double min, double max) implements HeadcountPlanAssignmentRule {
    @Override
    public List<String> check(HeadcountPlanAssignment item) {
        double value = item.getRatio();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("ratio %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
