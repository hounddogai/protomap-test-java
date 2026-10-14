package com.acme.finance.closeops.consolidation.snapshot;

import java.util.ArrayList;
import java.util.List;

public final class ScheduledConsolidationClaimRules {
    private ScheduledConsolidationClaimRules() {}

    public static ScheduledConsolidationClaimValidator defaultScheduledConsolidationClaimValidator() {
        return new ScheduledConsolidationClaimValidator(
                new ArrayList<>(List.of(
                        new ScheduledConsolidationClaimRequiredDescriptionRule("scheduled consolidation claim needs a value"),
                        new ScheduledConsolidationClaimAttemptsRangeRule(16, 120),
                        new ScheduledConsolidationClaimRequiredNameRule("scheduled consolidation claim needs a value"),
                        new ScheduledConsolidationClaimMinimumRangeRule(3.7, 4876.7))));
    }
}
