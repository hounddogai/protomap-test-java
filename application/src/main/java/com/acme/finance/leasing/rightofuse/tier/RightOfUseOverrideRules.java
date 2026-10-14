package com.acme.finance.leasing.rightofuse.tier;

import java.util.ArrayList;
import java.util.List;

public final class RightOfUseOverrideRules {
    private RightOfUseOverrideRules() {}

    public static RightOfUseOverrideValidator defaultRightOfUseOverrideValidator() {
        return new RightOfUseOverrideValidator(
                new ArrayList<>(List.of(
                        new RightOfUseOverrideCodeLengthRule(86400),
                        new RightOfUseOverrideAllowedCodeRule(new ArrayList<>(List.of("scheduled", "capped", "default"))),
                        new RightOfUseOverrideBudgetRangeRule(1.2, 1870.6),
                        new RightOfUseOverrideThresholdRangeRule(4.3, 60.7),
                        new RightOfUseOverrideRequiredLabelRule("right of use override needs an entry"),
                        new RightOfUseOverrideBookingDateRangeRule(1000, 86400))));
    }
}
