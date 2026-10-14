package com.acme.finance.regreport.submission.budget;

import java.util.ArrayList;
import java.util.List;

public record SubmissionSlotUpdatedAtRangeRule(int min, int max) implements SubmissionSlotRule {
    @Override
    public List<String> check(SubmissionSlot item) {
        int value = item.getUpdatedAt();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("updated at %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("updated at %s is above %s", value, max));
        }
        return problems;
    }
}
