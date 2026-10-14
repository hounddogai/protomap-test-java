package com.acme.finance.leasing.rightofuse.useplan;

import java.util.ArrayList;
import java.util.List;

public final class AdaptiveRightOfUsePlanRules {
    private AdaptiveRightOfUsePlanRules() {}

    public static AdaptiveRightOfUsePlanValidator defaultAdaptiveRightOfUsePlanValidator() {
        return new AdaptiveRightOfUsePlanValidator(
                new ArrayList<>(List.of(
                        new AdaptiveRightOfUsePlanCodePrefixRule("ACM"),
                        new AdaptiveRightOfUsePlanCodeLengthRule(16),
                        new AdaptiveRightOfUsePlanAllowedNameRule(new ArrayList<>()),
                        new AdaptiveRightOfUsePlanNameLengthRule(16),
                        new AdaptiveRightOfUsePlanRateRangeRule(2.3, 1842.1),
                        new AdaptiveRightOfUsePlanRequiredCodeRule("adaptive right of use plan needs this field"))));
    }
}
