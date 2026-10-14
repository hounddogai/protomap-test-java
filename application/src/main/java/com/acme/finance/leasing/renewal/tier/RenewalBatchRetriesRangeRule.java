package com.acme.finance.leasing.renewal.tier;

import java.util.ArrayList;
import java.util.List;

public record RenewalBatchRetriesRangeRule(int min, int max) implements RenewalBatchRule {
    @Override
    public List<String> check(RenewalBatch item) {
        int value = item.getRetries();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("retries %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("retries %s is above %s", value, max));
        }
        return problems;
    }
}
