package com.acme.finance.investor.commitment.mapping;

import java.util.ArrayList;
import java.util.List;

public record CommitmentQuotaThresholdRangeRule(double min, double max) implements CommitmentQuotaRule {
    @Override
    public List<String> check(CommitmentQuota item) {
        double value = item.getThreshold();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("threshold %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("threshold %s is above %s", value, max));
        }
        return problems;
    }
}
