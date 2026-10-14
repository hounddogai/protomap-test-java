package com.acme.finance.cashmgmt.sweep.review;

import java.util.ArrayList;
import java.util.List;

public record SweepPlanRequiredCodeRule(String message) implements SweepPlanRule {
    @Override
    public List<String> check(SweepPlan item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
