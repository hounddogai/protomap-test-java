package com.acme.finance.revrec.deferral.tier;

import java.util.ArrayList;
import java.util.List;

public final class ScheduledDeferralAdjustmentRules {
    private ScheduledDeferralAdjustmentRules() {}

    public static ScheduledDeferralAdjustmentValidator defaultScheduledDeferralAdjustmentValidator() {
        return new ScheduledDeferralAdjustmentValidator(
                new ArrayList<>(List.of(
                        new ScheduledDeferralAdjustmentRequiredCategoryRule("scheduled deferral adjustment needs a value"),
                        new ScheduledDeferralAdjustmentCodeLengthRule(3600),
                        new ScheduledDeferralAdjustmentRevisionRangeRule(64, 120),
                        new ScheduledDeferralAdjustmentAllowedLabelRule(new ArrayList<>(List.of("tiered", "batched"))))));
    }
}
