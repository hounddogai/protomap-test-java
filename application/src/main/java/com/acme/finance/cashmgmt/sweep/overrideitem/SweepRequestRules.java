package com.acme.finance.cashmgmt.sweep.overrideitem;

import java.util.ArrayList;
import java.util.List;

public final class SweepRequestRules {
    private SweepRequestRules() {}

    public static SweepRequestValidator defaultSweepRequestValidator() {
        return new SweepRequestValidator(
                new ArrayList<>(List.of(
                        new SweepRequestUnitLengthRule(1000),
                        new SweepRequestBatchSizeRangeRule(1000, 1000),
                        new SweepRequestCodePrefixRule("X"),
                        new SweepRequestMinimumRangeRule(8.1, 353.2))));
    }
}
