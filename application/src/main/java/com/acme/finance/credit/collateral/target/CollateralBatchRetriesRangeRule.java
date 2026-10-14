package com.acme.finance.credit.collateral.target;

import java.util.ArrayList;
import java.util.List;

public record CollateralBatchRetriesRangeRule(int min, int max) implements CollateralBatchRule {
    @Override
    public List<String> check(CollateralBatch item) {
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
