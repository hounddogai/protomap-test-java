package com.acme.finance.investor.commitment.score;

import java.util.ArrayList;
import java.util.List;

public record CappedCommitmentMappingFloorValueRangeRule(
        double min,
        double max) implements CappedCommitmentMappingRule {
    @Override
    public List<String> check(CappedCommitmentMapping item) {
        double value = item.getFloorValue();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("floor value %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("floor value %s is above %s", value, max));
        }
        return problems;
    }
}
