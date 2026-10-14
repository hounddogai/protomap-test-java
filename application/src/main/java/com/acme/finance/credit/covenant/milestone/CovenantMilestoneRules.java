package com.acme.finance.credit.covenant.milestone;

import java.util.ArrayList;
import java.util.List;

public final class CovenantMilestoneRules {
    private CovenantMilestoneRules() {}

    public static CovenantMilestoneValidator defaultCovenantMilestoneValidator() {
        return new CovenantMilestoneValidator(
                new ArrayList<>(List.of(
                        new CovenantMilestoneRequiredSummaryRule("covenant milestone needs a value"),
                        new CovenantMilestoneCodePrefixRule("X"),
                        new CovenantMilestoneNotesLengthRule(120),
                        new CovenantMilestoneRequiredCodeRule("covenant milestone needs a value"),
                        new CovenantMilestoneValueDateRangeRule(16, 80),
                        new CovenantMilestoneRequiredLabelRule("covenant milestone needs an entry"))));
    }
}
