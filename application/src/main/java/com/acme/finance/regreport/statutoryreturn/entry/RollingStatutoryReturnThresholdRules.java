package com.acme.finance.regreport.statutoryreturn.entry;

import java.util.ArrayList;
import java.util.List;

public final class RollingStatutoryReturnThresholdRules {
    private RollingStatutoryReturnThresholdRules() {}

    public static RollingStatutoryReturnThresholdValidator defaultRollingStatutoryReturnThresholdValidator() {
        return new RollingStatutoryReturnThresholdValidator(
                new ArrayList<>(List.of(
                        new RollingStatutoryReturnThresholdAllowedCostCenterRule(new ArrayList<>(List.of("scheduled"))),
                        new RollingStatutoryReturnThresholdRequiredNameRule(
                                "rolling statutory return threshold needs this field"),
                        new RollingStatutoryReturnThresholdRegionLengthRule(32),
                        new RollingStatutoryReturnThresholdRequiredCostCenterRule(
                                "rolling statutory return threshold needs a value"),
                        new RollingStatutoryReturnThresholdUpdatedAtRangeRule(16, 32))));
    }
}
