package com.acme.finance.investor.nav.threshold;

import java.util.ArrayList;
import java.util.List;

public final class NavRuleRules {
    private NavRuleRules() {}

    public static NavRuleValidator defaultNavRuleValidator() {
        return new NavRuleValidator(
                new ArrayList<>(List.of(
                        new NavRuleCapacityRangeRule(32, 32),
                        new NavRuleCodePrefixRule("ACM"),
                        new NavRuleExposureRangeRule(1.0, 1277.4))));
    }
}
