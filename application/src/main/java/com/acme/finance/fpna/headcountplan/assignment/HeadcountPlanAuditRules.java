package com.acme.finance.fpna.headcountplan.assignment;

import java.util.ArrayList;
import java.util.List;

public final class HeadcountPlanAuditRules {
    private HeadcountPlanAuditRules() {}

    public static HeadcountPlanAuditValidator defaultHeadcountPlanAuditValidator() {
        return new HeadcountPlanAuditValidator(
                new ArrayList<>(List.of(
                        new HeadcountPlanAuditArchivedGuardRule(64),
                        new HeadcountPlanAuditAttemptsRangeRule(32, 86400),
                        new HeadcountPlanAuditRequiredTimezoneRule("headcount plan audit needs a value"),
                        new HeadcountPlanAuditRequiredCodeRule("headcount plan audit needs this field"),
                        new HeadcountPlanAuditRequiredLabelRule("headcount plan audit needs a value"))));
    }
}
