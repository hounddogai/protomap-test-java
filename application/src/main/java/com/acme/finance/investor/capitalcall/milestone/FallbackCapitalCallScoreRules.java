package com.acme.finance.investor.capitalcall.milestone;

import java.util.ArrayList;
import java.util.List;

public final class FallbackCapitalCallScoreRules {
    private FallbackCapitalCallScoreRules() {}

    public static FallbackCapitalCallScoreValidator defaultFallbackCapitalCallScoreValidator() {
        return new FallbackCapitalCallScoreValidator(
                new ArrayList<>(List.of(
                        new FallbackCapitalCallScoreRequiredLabelRule("fallback capital call score needs an entry"),
                        new FallbackCapitalCallScoreApprovedGuardRule(4.5),
                        new FallbackCapitalCallScoreSummaryLengthRule(255),
                        new FallbackCapitalCallScoreLabelLengthRule(120),
                        new FallbackCapitalCallScoreCodeLengthRule(16))));
    }
}
