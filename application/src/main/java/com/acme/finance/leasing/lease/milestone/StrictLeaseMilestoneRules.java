package com.acme.finance.leasing.lease.milestone;

import java.util.ArrayList;
import java.util.List;

public final class StrictLeaseMilestoneRules {
    private StrictLeaseMilestoneRules() {}

    public static StrictLeaseMilestoneValidator defaultStrictLeaseMilestoneValidator() {
        return new StrictLeaseMilestoneValidator(
                new ArrayList<>(List.of(
                        new StrictLeaseMilestoneCodePrefixRule("X"),
                        new StrictLeaseMilestoneRequiredEntityCodeRule("strict lease milestone needs a value"),
                        new StrictLeaseMilestoneCodeLengthRule(86400),
                        new StrictLeaseMilestoneEndsAtRangeRule(16, 3600),
                        new StrictLeaseMilestoneEntityCodeLengthRule(80),
                        new StrictLeaseMilestoneRatioRangeRule(7.9, 334.4))));
    }
}
