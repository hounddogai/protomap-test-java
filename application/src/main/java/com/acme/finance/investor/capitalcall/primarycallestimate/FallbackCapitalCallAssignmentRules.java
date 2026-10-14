package com.acme.finance.investor.capitalcall.primarycallestimate;

import java.util.ArrayList;
import java.util.List;

public final class FallbackCapitalCallAssignmentRules {
    private FallbackCapitalCallAssignmentRules() {}

    public static FallbackCapitalCallAssignmentValidator defaultFallbackCapitalCallAssignmentValidator() {
        return new FallbackCapitalCallAssignmentValidator(
                new ArrayList<>(List.of(
                        new FallbackCapitalCallAssignmentAllowedCodeRule(new ArrayList<>(List.of("regional"))),
                        new FallbackCapitalCallAssignmentQuantityRangeRule(3600, 3600),
                        new FallbackCapitalCallAssignmentFloorValueRangeRule(0.1, 4062.6),
                        new FallbackCapitalCallAssignmentRequiredTitleRule("fallback capital call assignment needs a value"),
                        new FallbackCapitalCallAssignmentTitleLengthRule(120))));
    }
}
