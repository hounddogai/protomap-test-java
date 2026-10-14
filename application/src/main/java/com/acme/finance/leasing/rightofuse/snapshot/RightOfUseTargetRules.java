package com.acme.finance.leasing.rightofuse.snapshot;

import java.util.ArrayList;
import java.util.List;

public final class RightOfUseTargetRules {
    private RightOfUseTargetRules() {}

    public static RightOfUseTargetValidator defaultRightOfUseTargetValidator() {
        return new RightOfUseTargetValidator(
                new ArrayList<>(List.of(
                        new RightOfUseTargetRequiredNameRule("right of use target needs this field"),
                        new RightOfUseTargetRequiredCodeRule("right of use target needs a value"),
                        new RightOfUseTargetTimezoneLengthRule(1000),
                        new RightOfUseTargetGraceDaysRangeRule(1000, 86400),
                        new RightOfUseTargetRequiredTimezoneRule("right of use target needs a value"),
                        new RightOfUseTargetRequiredContactEmailRule("right of use target needs this field"))));
    }
}
