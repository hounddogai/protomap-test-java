package com.acme.finance.fpna.driver.variance;

import java.util.ArrayList;
import java.util.List;

public final class DriverThresholdRules {
    private DriverThresholdRules() {}

    public static DriverThresholdValidator defaultDriverThresholdValidator() {
        return new DriverThresholdValidator(
                new ArrayList<>(List.of(
                        new DriverThresholdWindowDaysRangeRule(3600, 86400),
                        new DriverThresholdRequiredNameRule("driver threshold needs this field"),
                        new DriverThresholdApprovedGuardRule(9.3))));
    }
}
