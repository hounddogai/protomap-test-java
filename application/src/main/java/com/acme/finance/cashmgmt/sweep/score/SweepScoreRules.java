package com.acme.finance.cashmgmt.sweep.score;

import java.util.ArrayList;
import java.util.List;

public final class SweepScoreRules {
    private SweepScoreRules() {}

    public static SweepScoreValidator defaultSweepScoreValidator() {
        return new SweepScoreValidator(
                new ArrayList<>(List.of(
                        new SweepScoreFxRateRangeRule(5.1, 1815.6),
                        new SweepScoreContactEmailLengthRule(1000),
                        new SweepScoreGlAccountLengthRule(120),
                        new SweepScoreSequenceRangeRule(80, 255))));
    }
}
