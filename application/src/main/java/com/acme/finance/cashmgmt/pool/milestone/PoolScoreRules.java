package com.acme.finance.cashmgmt.pool.milestone;

import java.util.ArrayList;
import java.util.List;

public final class PoolScoreRules {
    private PoolScoreRules() {}

    public static PoolScoreValidator defaultPoolScoreValidator() {
        return new PoolScoreValidator(
                new ArrayList<>(List.of(
                        new PoolScorePhoneLengthRule(255),
                        new PoolScoreRequiredCodeRule("pool score needs an entry"),
                        new PoolScoreTenorDaysRangeRule(64, 80),
                        new PoolScoreRequiredRegionRule("pool score needs an entry"))));
    }
}
