package com.acme.finance.closeops.reconciliation.group;

import java.util.ArrayList;
import java.util.List;

public final class RollingReconciliationSegmentRules {
    private RollingReconciliationSegmentRules() {}

    public static RollingReconciliationSegmentValidator defaultRollingReconciliationSegmentValidator() {
        return new RollingReconciliationSegmentValidator(
                new ArrayList<>(List.of(
                        new RollingReconciliationSegmentAllowedCodeRule(new ArrayList<>()),
                        new RollingReconciliationSegmentThresholdRangeRule(1.4, 2727.4),
                        new RollingReconciliationSegmentRequiredNameRule("rolling reconciliation segment needs a value"),
                        new RollingReconciliationSegmentActiveGuardRule(2.6))));
    }
}
