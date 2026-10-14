package com.acme.finance.investor.commitment.draft;

import java.util.ArrayList;
import java.util.List;

public record CommitmentTierEndsAtRangeRule(int min, int max) implements CommitmentTierRule {
    @Override
    public List<String> check(CommitmentTier item) {
        int value = item.getEndsAt();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("ends at %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("ends at %s is above %s", value, max));
        }
        return problems;
    }
}
