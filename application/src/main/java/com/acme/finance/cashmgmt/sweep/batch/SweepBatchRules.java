package com.acme.finance.cashmgmt.sweep.batch;

import java.util.ArrayList;
import java.util.List;

public final class SweepBatchRules {
    private SweepBatchRules() {}

    public static SweepBatchValidator defaultSweepBatchValidator() {
        return new SweepBatchValidator(
                new ArrayList<>(List.of(
                        new SweepBatchBatchSizeRangeRule(32, 255),
                        new SweepBatchPriorityRangeRule(32, 120),
                        new SweepBatchAllowedSourceRule(new ArrayList<>()),
                        new SweepBatchRequiredNameRule("sweep batch needs this field"))));
    }
}
