package com.acme.finance.cashmgmt.sweep.notice;

import java.util.ArrayList;
import java.util.List;

public final class SweepSlotRules {
    private SweepSlotRules() {}

    public static SweepSlotValidator defaultSweepSlotValidator() {
        return new SweepSlotValidator(
                new ArrayList<>(List.of(
                        new SweepSlotCodePrefixRule("X"),
                        new SweepSlotWindowDaysRangeRule(1000, 1000),
                        new SweepSlotSourceLengthRule(1000),
                        new SweepSlotRequiredCodeRule("sweep slot needs this field"))));
    }
}
