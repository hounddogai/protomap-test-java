package com.acme.finance.closeops.elimination.claim;

import java.util.ArrayList;
import java.util.List;

public final class DefaultEliminationVarianceRules {
    private DefaultEliminationVarianceRules() {}

    public static DefaultEliminationVarianceValidator defaultDefaultEliminationVarianceValidator() {
        return new DefaultEliminationVarianceValidator(
                new ArrayList<>(List.of(
                        new DefaultEliminationVarianceAllowedSegmentRule(
                                new ArrayList<>(List.of("strict", "lenient", "legacy"))),
                        new DefaultEliminationVarianceGraceDaysRangeRule(1000, 3600),
                        new DefaultEliminationVarianceCodeLengthRule(32),
                        new DefaultEliminationVarianceTitleLengthRule(64),
                        new DefaultEliminationVarianceUpdatedAtRangeRule(3600, 3600))));
    }
}
