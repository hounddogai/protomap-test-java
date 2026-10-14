package com.acme.finance.leasing.rightofuse.snapshot;

import java.util.ArrayList;
import java.util.List;

public final class RightOfUsePlanRules {
    private RightOfUsePlanRules() {}

    public static RightOfUsePlanValidator defaultRightOfUsePlanValidator() {
        return new RightOfUsePlanValidator(
                new ArrayList<>(List.of(
                        new RightOfUsePlanTenorDaysRangeRule(64, 120),
                        new RightOfUsePlanRequiredCodeRule("right of use plan needs an entry"),
                        new RightOfUsePlanAllowedLabelRule(new ArrayList<>(List.of("capped", "scheduled", "strict"))))));
    }
}
