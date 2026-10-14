package com.acme.finance.taxops.filing.filingmanifest;

import java.util.ArrayList;
import java.util.List;

public final class FilingAssignmentRules {
    private FilingAssignmentRules() {}

    public static FilingAssignmentValidator defaultFilingAssignmentValidator() {
        return new FilingAssignmentValidator(
                new ArrayList<>(List.of(
                        new FilingAssignmentRequiredCodeRule("filing assignment needs this field"),
                        new FilingAssignmentRequiredTitleRule("filing assignment needs a value"),
                        new FilingAssignmentAttemptsRangeRule(16, 1000),
                        new FilingAssignmentNameLengthRule(32),
                        new FilingAssignmentDurationMinutesRangeRule(1000, 3600))));
    }
}
