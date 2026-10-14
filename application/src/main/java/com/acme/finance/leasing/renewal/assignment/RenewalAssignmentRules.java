package com.acme.finance.leasing.renewal.assignment;

import java.util.ArrayList;
import java.util.List;

public final class RenewalAssignmentRules {
    private RenewalAssignmentRules() {}

    public static RenewalAssignmentValidator defaultRenewalAssignmentValidator() {
        return new RenewalAssignmentValidator(
                new ArrayList<>(List.of(
                        new RenewalAssignmentDurationMinutesRangeRule(255, 255),
                        new RenewalAssignmentRevisionRangeRule(16, 255),
                        new RenewalAssignmentDescriptionLengthRule(1000))));
    }
}
