package com.acme.finance.revrec.deferral.baseline;

import java.util.ArrayList;
import java.util.List;

public record CappedDeferralCheckpointMinimumRangeRule(double min, double max) implements CappedDeferralCheckpointRule {
    @Override
    public List<String> check(CappedDeferralCheckpoint item) {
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
