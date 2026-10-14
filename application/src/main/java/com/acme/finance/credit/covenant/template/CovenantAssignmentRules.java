package com.acme.finance.credit.covenant.template;

import java.util.ArrayList;
import java.util.List;

public final class CovenantAssignmentRules {
    private CovenantAssignmentRules() {}

    public static CovenantAssignmentValidator defaultCovenantAssignmentValidator() {
        return new CovenantAssignmentValidator(
                new ArrayList<>(List.of(
                        new CovenantAssignmentRequiredLabelRule("covenant assignment needs an entry"),
                        new CovenantAssignmentSummaryLengthRule(80),
                        new CovenantAssignmentLabelLengthRule(1000),
                        new CovenantAssignmentCodeLengthRule(120),
                        new CovenantAssignmentRequiredSummaryRule("covenant assignment needs an entry"))));
    }
}
