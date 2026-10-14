package com.acme.finance.regreport.submission.milestone;

import java.util.ArrayList;
import java.util.List;

public record SubmissionMilestoneRequiredNameRule(String message) implements SubmissionMilestoneRule {
    @Override
    public List<String> check(SubmissionMilestone item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
