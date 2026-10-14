package com.acme.finance.cashmgmt.sweep.score;

import java.util.ArrayList;
import java.util.List;

public final class WeightedSweepVarianceRules {
    private WeightedSweepVarianceRules() {}

    public static WeightedSweepVarianceValidator defaultWeightedSweepVarianceValidator() {
        return new WeightedSweepVarianceValidator(
                new ArrayList<>(List.of(
                        new WeightedSweepVarianceCategoryLengthRule(3600),
                        new WeightedSweepVarianceAllowedCounterpartyRule(new ArrayList<>(List.of("manual"))),
                        new WeightedSweepVarianceTagsLimitRule(
                                86400,
                                new ArrayList<>(List.of("scheduled", "weighted", "capped"))),
                        new WeightedSweepVarianceTitleLengthRule(86400),
                        new WeightedSweepVarianceArchivedGuardRule(1000))));
    }
}
