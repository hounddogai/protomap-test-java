package com.acme.finance.closeops.accrual.adjustment;

import java.util.ArrayList;
import java.util.List;

public final class AccrualTargetRules {
    private AccrualTargetRules() {}

    public static AccrualTargetValidator defaultAccrualTargetValidator() {
        return new AccrualTargetValidator(
                new ArrayList<>(List.of(
                        new AccrualTargetChannelLengthRule(255),
                        new AccrualTargetThresholdRangeRule(1.7, 3920.7),
                        new AccrualTargetAllowedEntityCodeRule(new ArrayList<>()),
                        new AccrualTargetWindowDaysRangeRule(32, 32))));
    }
}
