package com.acme.finance.credit.collateral.segment;

import java.util.ArrayList;
import java.util.List;

public record BatchedCollateralSegmentRetriesRangeRule(int min, int max) implements BatchedCollateralSegmentRule {
    @Override
    public List<String> check(BatchedCollateralSegment item) {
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
