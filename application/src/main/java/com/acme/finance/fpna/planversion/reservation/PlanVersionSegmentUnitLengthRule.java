package com.acme.finance.fpna.planversion.reservation;

import java.util.ArrayList;
import java.util.List;

public record PlanVersionSegmentUnitLengthRule(int maxLength) implements PlanVersionSegmentRule {
    @Override
    public List<String> check(PlanVersionSegment item) {
        int size = item.getUnit().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("unit is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
