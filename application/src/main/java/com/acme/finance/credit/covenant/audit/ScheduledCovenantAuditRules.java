package com.acme.finance.credit.covenant.audit;

import java.util.ArrayList;
import java.util.List;

public final class ScheduledCovenantAuditRules {
    private ScheduledCovenantAuditRules() {}

    public static ScheduledCovenantAuditValidator defaultScheduledCovenantAuditValidator() {
        return new ScheduledCovenantAuditValidator(
                new ArrayList<>(List.of(
                        new ScheduledCovenantAuditDurationMinutesRangeRule(255, 255),
                        new ScheduledCovenantAuditAllowedCodeRule(new ArrayList<>(List.of("batched"))),
                        new ScheduledCovenantAuditRequiredLabelRule("scheduled covenant audit needs this field"),
                        new ScheduledCovenantAuditDiscountRangeRule(3.9, 572.2),
                        new ScheduledCovenantAuditCodeLengthRule(120))));
    }
}
