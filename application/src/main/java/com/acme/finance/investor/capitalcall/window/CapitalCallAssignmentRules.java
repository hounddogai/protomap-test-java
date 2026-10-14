package com.acme.finance.investor.capitalcall.window;

import java.util.ArrayList;
import java.util.List;

public final class CapitalCallAssignmentRules {
    private CapitalCallAssignmentRules() {}

    public static CapitalCallAssignmentValidator defaultCapitalCallAssignmentValidator() {
        return new CapitalCallAssignmentValidator(
                new ArrayList<>(List.of(
                        new CapitalCallAssignmentDurationMinutesRangeRule(120, 1000),
                        new CapitalCallAssignmentValueDateRangeRule(120, 3600),
                        new CapitalCallAssignmentNameLengthRule(120),
                        new CapitalCallAssignmentRequiredCounterpartyRule("capital call assignment needs this field"))));
    }
}
