package com.acme.finance.credit.rating.cycle;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveRatingMappingApprovalLimitRangeRule(double min, double max) implements AdaptiveRatingMappingRule {
    @Override
    public List<String> check(AdaptiveRatingMapping item) {
        double value = item.getApprovalLimit();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("approval limit %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
