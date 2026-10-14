package com.acme.finance.fpna.driver.overrideitem;

import java.util.ArrayList;
import java.util.List;

public final class DriverPlanRules {
    private DriverPlanRules() {}

    public static DriverPlanValidator defaultDriverPlanValidator() {
        return new DriverPlanValidator(
                new ArrayList<>(List.of(
                        new DriverPlanRequiredSegmentRule("driver plan needs this field"),
                        new DriverPlanCodePrefixRule("X"),
                        new DriverPlanRequiredChannelRule("driver plan needs an entry"))));
    }
}
