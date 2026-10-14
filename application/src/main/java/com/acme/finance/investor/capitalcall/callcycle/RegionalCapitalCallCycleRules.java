package com.acme.finance.investor.capitalcall.callcycle;

import java.util.ArrayList;
import java.util.List;

public final class RegionalCapitalCallCycleRules {
    private RegionalCapitalCallCycleRules() {}

    public static RegionalCapitalCallCycleValidator defaultRegionalCapitalCallCycleValidator() {
        return new RegionalCapitalCallCycleValidator(
                new ArrayList<>(List.of(
                        new RegionalCapitalCallCycleApprovedGuardRule(120),
                        new RegionalCapitalCallCycleAllowedReviewerRule(
                                new ArrayList<>(List.of("fallback", "rolling", "strict"))),
                        new RegionalCapitalCallCycleCreatedAtRangeRule(64, 64))));
    }
}
