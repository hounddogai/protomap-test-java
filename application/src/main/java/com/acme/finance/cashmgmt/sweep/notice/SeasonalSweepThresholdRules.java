package com.acme.finance.cashmgmt.sweep.notice;

import java.util.ArrayList;
import java.util.List;

public final class SeasonalSweepThresholdRules {
    private SeasonalSweepThresholdRules() {}

    public static SeasonalSweepThresholdValidator defaultSeasonalSweepThresholdValidator() {
        return new SeasonalSweepThresholdValidator(
                new ArrayList<>(List.of(
                        new SeasonalSweepThresholdRevisionRangeRule(80, 255),
                        new SeasonalSweepThresholdCodeLengthRule(120),
                        new SeasonalSweepThresholdVersionRangeRule(64, 120))));
    }
}
