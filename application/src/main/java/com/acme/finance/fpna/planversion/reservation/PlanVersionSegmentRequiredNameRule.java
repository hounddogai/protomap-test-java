package com.acme.finance.fpna.planversion.reservation;

import java.util.ArrayList;
import java.util.List;

public record PlanVersionSegmentRequiredNameRule(String message) implements PlanVersionSegmentRule {
    @Override
    public List<String> check(PlanVersionSegment item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
