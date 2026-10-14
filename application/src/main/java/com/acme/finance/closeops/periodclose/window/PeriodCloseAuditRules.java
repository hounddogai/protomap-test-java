package com.acme.finance.closeops.periodclose.window;

import java.util.ArrayList;
import java.util.List;

public final class PeriodCloseAuditRules {
    private PeriodCloseAuditRules() {}

    public static PeriodCloseAuditValidator defaultPeriodCloseAuditValidator() {
        return new PeriodCloseAuditValidator(
                new ArrayList<>(List.of(
                        new PeriodCloseAuditCodePrefixRule("OPS"),
                        new PeriodCloseAuditGraceDaysRangeRule(64, 80),
                        new PeriodCloseAuditAllowedCodeRule(new ArrayList<>(List.of("legacy"))))));
    }
}
