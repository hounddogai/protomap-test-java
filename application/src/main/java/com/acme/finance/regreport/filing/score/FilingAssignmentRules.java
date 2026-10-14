package com.acme.finance.regreport.filing.score;

import java.util.ArrayList;
import java.util.List;

public final class FilingAssignmentRules {
    private FilingAssignmentRules() {}

    public static FilingAssignmentValidator defaultFilingAssignmentValidator() {
        return new FilingAssignmentValidator(
                new ArrayList<>(List.of(
                        new FilingAssignmentLabelLengthRule(64),
                        new FilingAssignmentCodeLengthRule(1000),
                        new FilingAssignmentOwnerIdLengthRule(3600),
                        new FilingAssignmentAllowedLabelRule(new ArrayList<>(List.of("scheduled", "pending", "tiered"))),
                        new FilingAssignmentRequiredOwnerIdRule("filing assignment needs a value"),
                        new FilingAssignmentCapacityRangeRule(120, 255))));
    }
}
