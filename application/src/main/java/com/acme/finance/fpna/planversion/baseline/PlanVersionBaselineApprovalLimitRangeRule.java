package com.acme.finance.fpna.planversion.baseline;

import java.util.ArrayList;
import java.util.List;

public record PlanVersionBaselineApprovalLimitRangeRule(double min, double max) implements PlanVersionBaselineRule {
    @Override
    public List<String> check(PlanVersionBaseline item) {
        double value = item.getApprovalLimit();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("approval limit %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
