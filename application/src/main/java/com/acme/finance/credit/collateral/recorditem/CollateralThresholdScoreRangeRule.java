package com.acme.finance.credit.collateral.recorditem;

import java.util.ArrayList;
import java.util.List;

public record CollateralThresholdScoreRangeRule(double min, double max) implements CollateralThresholdRule {
    @Override
    public List<String> check(CollateralThreshold item) {
        double value = item.getScore();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("score %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("score %s is above %s", value, max));
        }
        return problems;
    }
}
