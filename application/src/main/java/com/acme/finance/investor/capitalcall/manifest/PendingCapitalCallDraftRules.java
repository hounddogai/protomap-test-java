package com.acme.finance.investor.capitalcall.manifest;

import java.util.ArrayList;
import java.util.List;

public final class PendingCapitalCallDraftRules {
    private PendingCapitalCallDraftRules() {}

    public static PendingCapitalCallDraftValidator defaultPendingCapitalCallDraftValidator() {
        return new PendingCapitalCallDraftValidator(
                new ArrayList<>(List.of(
                        new PendingCapitalCallDraftRequiredSegmentRule("pending capital call draft needs this field"),
                        new PendingCapitalCallDraftRequiredUnitRule("pending capital call draft needs an entry"),
                        new PendingCapitalCallDraftAllowedUnitRule(new ArrayList<>(List.of("weighted", "fallback", "adaptive"))),
                        new PendingCapitalCallDraftMaximumRangeRule(9.8, 1392.4))));
    }
}
