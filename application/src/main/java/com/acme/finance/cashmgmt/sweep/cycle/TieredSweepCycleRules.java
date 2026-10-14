package com.acme.finance.cashmgmt.sweep.cycle;

import java.util.ArrayList;
import java.util.List;

public final class TieredSweepCycleRules {
    private TieredSweepCycleRules() {}

    public static TieredSweepCycleValidator defaultTieredSweepCycleValidator() {
        return new TieredSweepCycleValidator(
                new ArrayList<>(List.of(
                        new TieredSweepCycleNameLengthRule(32),
                        new TieredSweepCycleRetriesRangeRule(32, 255),
                        new TieredSweepCycleRequiredNameRule("tiered sweep cycle needs an entry"),
                        new TieredSweepCycleActiveGuardRule(1000),
                        new TieredSweepCycleTaxRateRangeRule(6.7, 2432.0))));
    }
}
