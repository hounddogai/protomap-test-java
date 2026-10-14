package com.acme.finance.regreport.submission.cycle;

import java.util.ArrayList;
import java.util.List;

public record GlobalSubmissionCycleMinimumRangeRule(double min, double max) implements GlobalSubmissionCycleRule {
    @Override
    public List<String> check(GlobalSubmissionCycle item) {
        double value = item.getMinimum();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("minimum %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("minimum %s is above %s", value, max));
        }
        return problems;
    }
}
