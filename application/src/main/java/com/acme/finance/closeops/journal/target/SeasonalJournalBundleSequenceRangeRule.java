package com.acme.finance.closeops.journal.target;

import java.util.ArrayList;
import java.util.List;

public record SeasonalJournalBundleSequenceRangeRule(int min, int max) implements SeasonalJournalBundleRule {
    @Override
    public List<String> check(SeasonalJournalBundle item) {
        int value = item.getSequence();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("sequence %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("sequence %s is above %s", value, max));
        }
        return problems;
    }
}
