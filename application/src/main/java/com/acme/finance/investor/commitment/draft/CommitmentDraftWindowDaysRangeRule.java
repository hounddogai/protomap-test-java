package com.acme.finance.investor.commitment.draft;

import java.util.ArrayList;
import java.util.List;

public record CommitmentDraftWindowDaysRangeRule(int min, int max) implements CommitmentDraftRule {
    @Override
    public List<String> check(CommitmentDraft item) {
        int value = item.getWindowDays();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("window days %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("window days %s is above %s", value, max));
        }
        return problems;
    }
}
