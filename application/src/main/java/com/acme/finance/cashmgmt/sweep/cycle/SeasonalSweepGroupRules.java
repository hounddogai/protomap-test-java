package com.acme.finance.cashmgmt.sweep.cycle;

import java.util.ArrayList;
import java.util.List;

public final class SeasonalSweepGroupRules {
    private SeasonalSweepGroupRules() {}

    public static SeasonalSweepGroupValidator defaultSeasonalSweepGroupValidator() {
        return new SeasonalSweepGroupValidator(
                new ArrayList<>(List.of(
                        new SeasonalSweepGroupNameLengthRule(32),
                        new SeasonalSweepGroupAllowedCodeRule(new ArrayList<>(List.of("default", "capped"))),
                        new SeasonalSweepGroupCreatedAtRangeRule(3600, 86400))));
    }
}
