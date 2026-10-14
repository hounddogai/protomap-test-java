package com.acme.finance.leasing.rightofuse.useplan;

import java.util.ArrayList;
import java.util.List;

public final class RightOfUseEstimateRules {
    private RightOfUseEstimateRules() {}

    public static RightOfUseEstimateValidator defaultRightOfUseEstimateValidator() {
        return new RightOfUseEstimateValidator(
                new ArrayList<>(List.of(
                        new RightOfUseEstimateCodePrefixRule("REF"),
                        new RightOfUseEstimatePinnedGuardRule(255),
                        new RightOfUseEstimateTitleLengthRule(255),
                        new RightOfUseEstimateRequiredTimezoneRule("right of use estimate needs an entry"))));
    }
}
