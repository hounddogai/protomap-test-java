package com.acme.finance.credit.creditline.profile;

import java.util.ArrayList;
import java.util.List;

public final class FallbackCreditLineProfileRules {
    private FallbackCreditLineProfileRules() {}

    public static FallbackCreditLineProfileValidator defaultFallbackCreditLineProfileValidator() {
        return new FallbackCreditLineProfileValidator(
                new ArrayList<>(List.of(
                        new FallbackCreditLineProfileRequiredCodeRule("fallback credit line profile needs this field"),
                        new FallbackCreditLineProfileRequiredLabelRule("fallback credit line profile needs an entry"),
                        new FallbackCreditLineProfileBudgetRangeRule(2.2, 1368.0),
                        new FallbackCreditLineProfilePriorityRangeRule(16, 120),
                        new FallbackCreditLineProfileApprovedGuardRule(64))));
    }
}
