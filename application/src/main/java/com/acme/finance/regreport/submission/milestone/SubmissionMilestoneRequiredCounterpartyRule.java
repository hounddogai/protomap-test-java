package com.acme.finance.regreport.submission.milestone;

import java.util.ArrayList;
import java.util.List;

public record SubmissionMilestoneRequiredCounterpartyRule(String message) implements SubmissionMilestoneRule {
    @Override
    public List<String> check(SubmissionMilestone item) {
        if ("".equals(item.getCounterparty().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
