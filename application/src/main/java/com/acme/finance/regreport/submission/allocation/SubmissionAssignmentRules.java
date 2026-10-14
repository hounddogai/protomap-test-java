package com.acme.finance.regreport.submission.allocation;

import java.util.ArrayList;
import java.util.List;

public final class SubmissionAssignmentRules {
    private SubmissionAssignmentRules() {}

    public static SubmissionAssignmentValidator defaultSubmissionAssignmentValidator() {
        return new SubmissionAssignmentValidator(
                new ArrayList<>(List.of(
                        new SubmissionAssignmentRequiredCodeRule("submission assignment needs this field"),
                        new SubmissionAssignmentArchivedGuardRule(255),
                        new SubmissionAssignmentCodeLengthRule(1000),
                        new SubmissionAssignmentMaximumRangeRule(2.9, 3785.5),
                        new SubmissionAssignmentNameLengthRule(1000))));
    }
}
