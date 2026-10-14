package com.acme.finance.credit.collateral.policy;

import java.util.ArrayList;
import java.util.List;

public record CollateralCheckpointLimitRangeRule(int min, int max) implements CollateralCheckpointRule {
    @Override
    public List<String> check(CollateralCheckpoint item) {
        int value = item.getLimit();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("limit %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("limit %s is above %s", value, max));
        }
        return problems;
    }
}
