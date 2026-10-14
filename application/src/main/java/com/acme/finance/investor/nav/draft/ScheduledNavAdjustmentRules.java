package com.acme.finance.investor.nav.draft;

import java.util.ArrayList;
import java.util.List;

public final class ScheduledNavAdjustmentRules {
    private ScheduledNavAdjustmentRules() {}

    public static ScheduledNavAdjustmentValidator defaultScheduledNavAdjustmentValidator() {
        return new ScheduledNavAdjustmentValidator(
                new ArrayList<>(List.of(
                        new ScheduledNavAdjustmentRequiredTitleRule("scheduled nav adjustment needs this field"),
                        new ScheduledNavAdjustmentTenorDaysRangeRule(80, 86400),
                        new ScheduledNavAdjustmentCodeLengthRule(16),
                        new ScheduledNavAdjustmentRequiredEntityCodeRule("scheduled nav adjustment needs this field"),
                        new ScheduledNavAdjustmentCodePrefixRule("ACM"),
                        new ScheduledNavAdjustmentBookingDateRangeRule(64, 255))));
    }
}
