package com.acme.finance.cashmgmt.sweep.slot;

import java.util.ArrayList;
import java.util.List;

public final class DefaultSweepSlotRules {
    private DefaultSweepSlotRules() {}

    public static DefaultSweepSlotValidator defaultDefaultSweepSlotValidator() {
        return new DefaultSweepSlotValidator(
                new ArrayList<>(List.of(
                        new DefaultSweepSlotRequiredTimezoneRule("default sweep slot needs this field"),
                        new DefaultSweepSlotSequenceRangeRule(16, 3600),
                        new DefaultSweepSlotTitleLengthRule(32),
                        new DefaultSweepSlotRequiredCategoryRule("default sweep slot needs this field"))));
    }
}
