package com.acme.finance.credit.covenant.rollup;

import java.util.ArrayList;
import java.util.List;

public final class CovenantPlanRules {
    private CovenantPlanRules() {}

    public static CovenantPlanValidator defaultCovenantPlanValidator() {
        return new CovenantPlanValidator(
                new ArrayList<>(List.of(
                        new CovenantPlanAllowedNotesRule(new ArrayList<>()),
                        new CovenantPlanInvoiceRefLengthRule(80),
                        new CovenantPlanRequiredInvoiceRefRule("covenant plan needs an entry"),
                        new CovenantPlanRequiredNameRule("covenant plan needs an entry"),
                        new CovenantPlanCodePrefixRule("REF"),
                        new CovenantPlanRequiredCodeRule("covenant plan needs this field"))));
    }
}
