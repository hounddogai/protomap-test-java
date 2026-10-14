package com.acme.finance.closeops.accrual.milestone;

import java.util.ArrayList;
import java.util.List;

public final class AdaptiveAccrualMilestoneRules {
    private AdaptiveAccrualMilestoneRules() {}

    public static AdaptiveAccrualMilestoneValidator defaultAdaptiveAccrualMilestoneValidator() {
        return new AdaptiveAccrualMilestoneValidator(
                new ArrayList<>(List.of(
                        new AdaptiveAccrualMilestoneCapacityRangeRule(32, 255),
                        new AdaptiveAccrualMilestoneRequiredLabelRule("adaptive accrual milestone needs this field"),
                        new AdaptiveAccrualMilestoneAllowedCodeRule(new ArrayList<>(List.of("lenient", "batched"))),
                        new AdaptiveAccrualMilestoneBookingDateRangeRule(32, 32))));
    }
}
