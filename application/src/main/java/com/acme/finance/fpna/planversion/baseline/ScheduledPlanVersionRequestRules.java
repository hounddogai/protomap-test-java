package com.acme.finance.fpna.planversion.baseline;

import java.util.ArrayList;
import java.util.List;

public final class ScheduledPlanVersionRequestRules {
    private ScheduledPlanVersionRequestRules() {}

    public static ScheduledPlanVersionRequestValidator defaultScheduledPlanVersionRequestValidator() {
        return new ScheduledPlanVersionRequestValidator(
                new ArrayList<>(List.of(
                        new ScheduledPlanVersionRequestDiscountRangeRule(7.6, 249.5),
                        new ScheduledPlanVersionRequestTitleLengthRule(255),
                        new ScheduledPlanVersionRequestRequiredCodeRule("scheduled plan version request needs this field"),
                        new ScheduledPlanVersionRequestLedgerCodeLengthRule(86400),
                        new ScheduledPlanVersionRequestCodeLengthRule(80),
                        new ScheduledPlanVersionRequestRequiredTitleRule("scheduled plan version request needs this field"))));
    }
}
