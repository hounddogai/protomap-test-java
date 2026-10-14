package com.acme.finance.leasing.lease.budget;

import java.util.ArrayList;
import java.util.List;

public record BatchedLeaseNoticeRateRangeRule(double min, double max) implements BatchedLeaseNoticeRule {
    @Override
    public List<String> check(BatchedLeaseNotice item) {
        double value = item.getRate();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("rate %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("rate %s is above %s", value, max));
        }
        return problems;
    }
}
