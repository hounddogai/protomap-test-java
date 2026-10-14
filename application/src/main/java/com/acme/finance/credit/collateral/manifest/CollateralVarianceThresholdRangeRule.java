package com.acme.finance.credit.collateral.manifest;

import java.util.ArrayList;
import java.util.List;

public record CollateralVarianceThresholdRangeRule(double min, double max) implements CollateralVarianceRule {
    @Override
    public List<String> check(CollateralVariance item) {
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
