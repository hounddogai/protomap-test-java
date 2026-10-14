package com.acme.finance.fpna.driver.overrideitem;

import java.util.ArrayList;
import java.util.List;

public final class DriverBaselineRules {
    private DriverBaselineRules() {}

    public static DriverBaselineValidator defaultDriverBaselineValidator() {
        return new DriverBaselineValidator(
                new ArrayList<>(List.of(
                        new DriverBaselineTitleLengthRule(3600),
                        new DriverBaselineCodeLengthRule(32),
                        new DriverBaselineVisibleGuardRule(16),
                        new DriverBaselineTagsLimitRule(80, new ArrayList<>()),
                        new DriverBaselineLimitRangeRule(32, 1000))));
    }
}
