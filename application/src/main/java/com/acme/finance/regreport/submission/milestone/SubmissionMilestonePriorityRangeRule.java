package com.acme.finance.regreport.submission.milestone;

import java.util.ArrayList;
import java.util.List;

public record SubmissionMilestonePriorityRangeRule(int min, int max) implements SubmissionMilestoneRule {
    @Override
    public List<String> check(SubmissionMilestone item) {
        int value = item.getPriority();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("priority %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("priority %s is above %s", value, max));
        }
        return problems;
    }
}
