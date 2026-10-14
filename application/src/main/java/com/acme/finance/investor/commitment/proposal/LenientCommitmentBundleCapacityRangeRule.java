package com.acme.finance.investor.commitment.proposal;

import java.util.ArrayList;
import java.util.List;

public record LenientCommitmentBundleCapacityRangeRule(int min, int max) implements LenientCommitmentBundleRule {
    @Override
    public List<String> check(LenientCommitmentBundle item) {
        int value = item.getCapacity();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("capacity %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("capacity %s is above %s", value, max));
        }
        return problems;
    }
}
