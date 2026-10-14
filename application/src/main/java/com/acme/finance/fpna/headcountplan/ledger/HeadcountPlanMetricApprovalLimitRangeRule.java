package com.acme.finance.fpna.headcountplan.ledger;

import java.util.ArrayList;
import java.util.List;

public record HeadcountPlanMetricApprovalLimitRangeRule(double min, double max) implements HeadcountPlanMetricRule {
    @Override
    public List<String> check(HeadcountPlanMetric item) {
        double value = item.getApprovalLimit();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("approval limit %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
