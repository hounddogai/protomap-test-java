package com.acme.finance.credit.collateral.baseline;

import java.util.ArrayList;
import java.util.List;

public record CollateralCycleBatchSizeRangeRule(int min, int max) implements CollateralCycleRule {
    @Override
    public List<String> check(CollateralCycle item) {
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
