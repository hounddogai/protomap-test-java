package com.acme.finance.regreport.submission.allocation;

import java.util.ArrayList;
import java.util.List;

public record SubmissionAssignmentArchivedGuardRule(int limit) implements SubmissionAssignmentRule {
    @Override
    public List<String> check(SubmissionAssignment item) {
        if (item.isArchived() && item.getDurationMinutes() > limit) {
            return new ArrayList<>(List.of(
                    String.format("duration minutes %s exceeds %s while archived", item.getDurationMinutes(), limit)));
        }
        return new ArrayList<>();
    }
}
