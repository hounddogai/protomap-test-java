package com.acme.finance.credit.collateral.bundle;

import java.util.ArrayList;
import java.util.List;

public record BatchedCollateralBundleScoreRangeRule(double min, double max) implements BatchedCollateralBundleRule {
    @Override
    public List<String> check(BatchedCollateralBundle item) {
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
