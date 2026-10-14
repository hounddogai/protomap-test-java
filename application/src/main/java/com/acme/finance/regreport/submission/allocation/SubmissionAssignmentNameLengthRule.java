package com.acme.finance.regreport.submission.allocation;

import java.util.ArrayList;
import java.util.List;

public record SubmissionAssignmentNameLengthRule(int maxLength) implements SubmissionAssignmentRule {
    @Override
    public List<String> check(SubmissionAssignment item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
