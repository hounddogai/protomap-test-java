package com.acme.finance.spendctl.policybreach.batch;

import java.util.ArrayList;
import java.util.List;

public record PolicyBreachBatchApprovalLimitRangeRule(double min, double max) implements PolicyBreachBatchRule {
    @Override
    public List<String> check(PolicyBreachBatch item) {
        double value = item.getApprovalLimit();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("approval limit %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
