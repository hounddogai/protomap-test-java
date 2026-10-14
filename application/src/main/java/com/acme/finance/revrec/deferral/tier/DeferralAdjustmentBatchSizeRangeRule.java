package com.acme.finance.revrec.deferral.tier;

import java.util.ArrayList;
import java.util.List;

public record DeferralAdjustmentBatchSizeRangeRule(int min, int max) implements DeferralAdjustmentRule {
    @Override
    public List<String> check(DeferralAdjustment item) {
        int value = item.getBatchSize();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("batch size %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("batch size %s is above %s", value, max));
        }
        return problems;
    }
}
