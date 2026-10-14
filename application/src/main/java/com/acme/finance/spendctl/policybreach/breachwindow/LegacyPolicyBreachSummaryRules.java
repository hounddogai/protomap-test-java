package com.acme.finance.spendctl.policybreach.breachwindow;

import java.util.ArrayList;
import java.util.List;

public final class LegacyPolicyBreachSummaryRules {
    private LegacyPolicyBreachSummaryRules() {}

    public static LegacyPolicyBreachSummaryValidator defaultLegacyPolicyBreachSummaryValidator() {
        return new LegacyPolicyBreachSummaryValidator(
                new ArrayList<>(List.of(
                        new LegacyPolicyBreachSummaryWindowDaysRangeRule(64, 80),
                        new LegacyPolicyBreachSummaryRequiredCodeRule("legacy policy breach summary needs an entry"),
                        new LegacyPolicyBreachSummaryCodePrefixRule("Q"),
                        new LegacyPolicyBreachSummaryArchivedGuardRule(3600))));
    }
}
