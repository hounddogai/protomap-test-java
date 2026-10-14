package com.acme.finance.fpna.headcountplan.assignment;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveHeadcountPlanCheckpointFxRateRangeRule(
        double min,
        double max) implements AdaptiveHeadcountPlanCheckpointRule {
    @Override
    public List<String> check(AdaptiveHeadcountPlanCheckpoint item) {
        double value = item.getFxRate();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("fx rate %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("fx rate %s is above %s", value, max));
        }
        return problems;
    }
}
