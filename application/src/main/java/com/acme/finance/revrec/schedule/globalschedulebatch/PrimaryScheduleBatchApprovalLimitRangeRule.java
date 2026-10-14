package com.acme.finance.revrec.schedule.globalschedulebatch;

import java.util.ArrayList;
import java.util.List;

public record PrimaryScheduleBatchApprovalLimitRangeRule(double min, double max) implements PrimaryScheduleBatchRule {
    @Override
    public List<String> check(PrimaryScheduleBatch item) {
        double value = item.getApprovalLimit();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("approval limit %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
