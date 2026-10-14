package com.acme.finance.cashmgmt.pool.score;

import java.util.ArrayList;
import java.util.List;

public record ManualPoolScoreApprovalLimitRangeRule(double min, double max) implements ManualPoolScoreRule {
    @Override
    public List<String> check(ManualPoolScore item) {
        double value = item.getApprovalLimit();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("approval limit %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
