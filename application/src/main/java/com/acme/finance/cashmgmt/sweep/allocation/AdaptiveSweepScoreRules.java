package com.acme.finance.cashmgmt.sweep.allocation;

import java.util.ArrayList;
import java.util.List;

public final class AdaptiveSweepScoreRules {
    private AdaptiveSweepScoreRules() {}

    public static AdaptiveSweepScoreValidator defaultAdaptiveSweepScoreValidator() {
        return new AdaptiveSweepScoreValidator(
                new ArrayList<>(List.of(
                        new AdaptiveSweepScoreAllowedNameRule(new ArrayList<>()),
                        new AdaptiveSweepScoreNameLengthRule(80),
                        new AdaptiveSweepScoreTenorDaysRangeRule(16, 64))));
    }
}
