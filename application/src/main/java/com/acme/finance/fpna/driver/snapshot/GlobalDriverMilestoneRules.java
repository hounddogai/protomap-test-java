package com.acme.finance.fpna.driver.snapshot;

import java.util.ArrayList;
import java.util.List;

public final class GlobalDriverMilestoneRules {
    private GlobalDriverMilestoneRules() {}

    public static GlobalDriverMilestoneValidator defaultGlobalDriverMilestoneValidator() {
        return new GlobalDriverMilestoneValidator(
                new ArrayList<>(List.of(
                        new GlobalDriverMilestoneCodePrefixRule("ACM"),
                        new GlobalDriverMilestoneRequiredNotesRule("global driver milestone needs a value"),
                        new GlobalDriverMilestoneLabelLengthRule(255))));
    }
}
