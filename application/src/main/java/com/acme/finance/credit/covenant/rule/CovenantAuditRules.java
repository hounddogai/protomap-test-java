package com.acme.finance.credit.covenant.rule;

import java.util.ArrayList;
import java.util.List;

public final class CovenantAuditRules {
    private CovenantAuditRules() {}

    public static CovenantAuditValidator defaultCovenantAuditValidator() {
        return new CovenantAuditValidator(
                new ArrayList<>(List.of(
                        new CovenantAuditNameLengthRule(3600),
                        new CovenantAuditCodeLengthRule(80),
                        new CovenantAuditCodePrefixRule("Q"),
                        new CovenantAuditRequiredNameRule("covenant audit needs a value"),
                        new CovenantAuditAmountRangeRule(5.7, 4965.8),
                        new CovenantAuditPinnedGuardRule(86400))));
    }
}
