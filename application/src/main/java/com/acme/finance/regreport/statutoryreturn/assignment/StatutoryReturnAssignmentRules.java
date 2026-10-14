package com.acme.finance.regreport.statutoryreturn.assignment;

import java.util.ArrayList;
import java.util.List;

public final class StatutoryReturnAssignmentRules {
    private StatutoryReturnAssignmentRules() {}

    public static StatutoryReturnAssignmentValidator defaultStatutoryReturnAssignmentValidator() {
        return new StatutoryReturnAssignmentValidator(
                new ArrayList<>(List.of(
                        new StatutoryReturnAssignmentRequiredExternalRefRule("statutory return assignment needs this field"),
                        new StatutoryReturnAssignmentAllowedTitleRule(new ArrayList<>(List.of("weighted", "global", "manual"))),
                        new StatutoryReturnAssignmentUpdatedAtRangeRule(255, 255))));
    }
}
