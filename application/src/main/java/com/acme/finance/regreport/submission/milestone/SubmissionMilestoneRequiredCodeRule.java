package com.acme.finance.regreport.submission.milestone;

import java.util.ArrayList;
import java.util.List;

public record SubmissionMilestoneRequiredCodeRule(String message) implements SubmissionMilestoneRule {
    @Override
    public List<String> check(SubmissionMilestone item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
