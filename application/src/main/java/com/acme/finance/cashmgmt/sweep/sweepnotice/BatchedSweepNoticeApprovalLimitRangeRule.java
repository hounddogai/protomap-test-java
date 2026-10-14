package com.acme.finance.cashmgmt.sweep.sweepnotice;

import java.util.ArrayList;
import java.util.List;

public record BatchedSweepNoticeApprovalLimitRangeRule(double min, double max) implements BatchedSweepNoticeRule {
    @Override
    public List<String> check(BatchedSweepNotice item) {
        double value = item.getApprovalLimit();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("approval limit %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
