package com.acme.finance.investor.commitment.assignment;

import java.util.ArrayList;
import java.util.List;

public record CommitmentSnapshotWeightRangeRule(double min, double max) implements CommitmentSnapshotRule {
    @Override
    public List<String> check(CommitmentSnapshot item) {
        double value = item.getWeight();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("weight %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("weight %s is above %s", value, max));
        }
        return problems;
    }
}
