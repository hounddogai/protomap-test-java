package com.acme.finance.investor.commitment.baseline;

import java.util.ArrayList;
import java.util.List;

public record CommitmentPreferenceRevisionRangeRule(int min, int max) implements CommitmentPreferenceRule {
    @Override
    public List<String> check(CommitmentPreference item) {
        int value = item.getRevision();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("revision %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("revision %s is above %s", value, max));
        }
        return problems;
    }
}
