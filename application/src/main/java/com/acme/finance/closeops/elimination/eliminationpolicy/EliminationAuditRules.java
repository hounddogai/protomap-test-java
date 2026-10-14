package com.acme.finance.closeops.elimination.eliminationpolicy;

import java.util.ArrayList;
import java.util.List;

public final class EliminationAuditRules {
    private EliminationAuditRules() {}

    public static EliminationAuditValidator defaultEliminationAuditValidator() {
        return new EliminationAuditValidator(
                new ArrayList<>(List.of(
                        new EliminationAuditActiveGuardRule(9.2),
                        new EliminationAuditSequenceRangeRule(16, 1000),
                        new EliminationAuditRequiredLabelRule("elimination audit needs a value"),
                        new EliminationAuditRequiredCodeRule("elimination audit needs a value"),
                        new EliminationAuditCapacityRangeRule(64, 80),
                        new EliminationAuditAllowedLabelRule(new ArrayList<>()))));
    }
}
