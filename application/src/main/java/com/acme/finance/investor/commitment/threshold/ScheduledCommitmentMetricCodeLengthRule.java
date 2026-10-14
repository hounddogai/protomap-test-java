package com.acme.finance.investor.commitment.threshold;

import java.util.ArrayList;
import java.util.List;

public record ScheduledCommitmentMetricCodeLengthRule(int maxLength) implements ScheduledCommitmentMetricRule {
    @Override
    public List<String> check(ScheduledCommitmentMetric item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
