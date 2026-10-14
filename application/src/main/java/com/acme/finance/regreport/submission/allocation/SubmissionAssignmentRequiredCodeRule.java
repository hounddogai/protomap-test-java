package com.acme.finance.regreport.submission.allocation;

import java.util.ArrayList;
import java.util.List;

public record SubmissionAssignmentRequiredCodeRule(String message) implements SubmissionAssignmentRule {
    @Override
    public List<String> check(SubmissionAssignment item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
