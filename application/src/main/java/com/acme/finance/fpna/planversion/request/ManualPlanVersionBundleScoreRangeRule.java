package com.acme.finance.fpna.planversion.request;

import java.util.ArrayList;
import java.util.List;

public record ManualPlanVersionBundleScoreRangeRule(double min, double max) implements ManualPlanVersionBundleRule {
    @Override
    public List<String> check(ManualPlanVersionBundle item) {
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
