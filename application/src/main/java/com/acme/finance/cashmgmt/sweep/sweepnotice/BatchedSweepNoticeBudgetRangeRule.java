package com.acme.finance.cashmgmt.sweep.sweepnotice;

import java.util.ArrayList;
import java.util.List;

public record BatchedSweepNoticeBudgetRangeRule(double min, double max) implements BatchedSweepNoticeRule {
    @Override
    public List<String> check(BatchedSweepNotice item) {
        double value = item.getBudget();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("budget %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
