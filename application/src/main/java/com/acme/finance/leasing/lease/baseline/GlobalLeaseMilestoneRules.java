package com.acme.finance.leasing.lease.baseline;

import java.util.ArrayList;
import java.util.List;

public final class GlobalLeaseMilestoneRules {
    private GlobalLeaseMilestoneRules() {}

    public static GlobalLeaseMilestoneValidator defaultGlobalLeaseMilestoneValidator() {
        return new GlobalLeaseMilestoneValidator(
                new ArrayList<>(List.of(
                        new GlobalLeaseMilestoneCodePrefixRule("OPS"),
                        new GlobalLeaseMilestoneCapacityRangeRule(80, 3600),
                        new GlobalLeaseMilestoneCodeLengthRule(3600),
                        new GlobalLeaseMilestoneTenorDaysRangeRule(32, 1000),
                        new GlobalLeaseMilestoneDurationMinutesRangeRule(255, 1000),
                        new GlobalLeaseMilestoneRequiredCodeRule("global lease milestone needs a value"))));
    }
}
