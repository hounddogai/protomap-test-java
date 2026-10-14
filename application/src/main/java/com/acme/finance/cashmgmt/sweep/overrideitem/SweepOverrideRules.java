package com.acme.finance.cashmgmt.sweep.overrideitem;

import java.util.ArrayList;
import java.util.List;

public final class SweepOverrideRules {
    private SweepOverrideRules() {}

    public static SweepOverrideValidator defaultSweepOverrideValidator() {
        return new SweepOverrideValidator(
                new ArrayList<>(List.of(
                        new SweepOverrideCodePrefixRule("OPS"),
                        new SweepOverrideCodeLengthRule(120),
                        new SweepOverrideThresholdRangeRule(3.4, 1499.1))));
    }
}
