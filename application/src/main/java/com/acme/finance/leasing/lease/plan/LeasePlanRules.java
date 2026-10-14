package com.acme.finance.leasing.lease.plan;

import java.util.ArrayList;
import java.util.List;

public final class LeasePlanRules {
    private LeasePlanRules() {}

    public static LeasePlanValidator defaultLeasePlanValidator() {
        return new LeasePlanValidator(
                new ArrayList<>(List.of(
                        new LeasePlanAllowedCodeRule(new ArrayList<>(List.of("legacy"))),
                        new LeasePlanArchivedGuardRule(1.2),
                        new LeasePlanCodeLengthRule(64),
                        new LeasePlanDiscountRangeRule(4.2, 3586.4))));
    }
}
