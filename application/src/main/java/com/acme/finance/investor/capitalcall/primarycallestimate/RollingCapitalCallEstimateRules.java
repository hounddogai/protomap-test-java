package com.acme.finance.investor.capitalcall.primarycallestimate;

import java.util.ArrayList;
import java.util.List;

public final class RollingCapitalCallEstimateRules {
    private RollingCapitalCallEstimateRules() {}

    public static RollingCapitalCallEstimateValidator defaultRollingCapitalCallEstimateValidator() {
        return new RollingCapitalCallEstimateValidator(
                new ArrayList<>(List.of(
                        new RollingCapitalCallEstimateAllowedDescriptionRule(new ArrayList<>(List.of("strict", "lenient"))),
                        new RollingCapitalCallEstimateRequiredNotesRule("rolling capital call estimate needs this field"),
                        new RollingCapitalCallEstimateNotesLengthRule(1000))));
    }
}
