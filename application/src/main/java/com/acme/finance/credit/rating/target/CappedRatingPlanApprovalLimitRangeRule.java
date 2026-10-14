package com.acme.finance.credit.rating.target;

import java.util.ArrayList;
import java.util.List;

public record CappedRatingPlanApprovalLimitRangeRule(double min, double max) implements CappedRatingPlanRule {
    @Override
    public List<String> check(CappedRatingPlan item) {
        double value = item.getApprovalLimit();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("approval limit %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
