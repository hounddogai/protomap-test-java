package com.acme.finance.investor.distribution.assignment;

import java.util.ArrayList;
import java.util.List;

public final class StrictDistributionAssignmentRules {
    private StrictDistributionAssignmentRules() {}

    public static StrictDistributionAssignmentValidator defaultStrictDistributionAssignmentValidator() {
        return new StrictDistributionAssignmentValidator(
                new ArrayList<>(List.of(
                        new StrictDistributionAssignmentRequiredCodeRule("strict distribution assignment needs this field"),
                        new StrictDistributionAssignmentRequiredLabelRule("strict distribution assignment needs an entry"),
                        new StrictDistributionAssignmentRequiredNameRule("strict distribution assignment needs an entry"),
                        new StrictDistributionAssignmentAllowedNotesRule(new ArrayList<>()))));
    }
}
