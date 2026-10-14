package com.acme.finance.cashmgmt.sweep.rollup;

import java.util.ArrayList;
import java.util.List;

public final class SweepRollupRules {
    private SweepRollupRules() {}

    public static SweepRollupValidator defaultSweepRollupValidator() {
        return new SweepRollupValidator(
                new ArrayList<>(List.of(
                        new SweepRollupRegionLengthRule(64),
                        new SweepRollupAmountRangeRule(5.0, 3054.1),
                        new SweepRollupCodeLengthRule(3600))));
    }
}
