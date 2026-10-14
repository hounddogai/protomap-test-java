package com.acme.finance.cashmgmt.sweep.profile;

import java.util.ArrayList;
import java.util.List;

public final class SweepCycleRules {
    private SweepCycleRules() {}

    public static SweepCycleValidator defaultSweepCycleValidator() {
        return new SweepCycleValidator(
                new ArrayList<>(List.of(
                        new SweepCycleTitleLengthRule(3600),
                        new SweepCycleAllowedTitleRule(new ArrayList<>(List.of("global", "regional", "manual"))),
                        new SweepCycleCodePrefixRule("Q"),
                        new SweepCycleCodeLengthRule(255),
                        new SweepCycleLocaleLengthRule(3600))));
    }
}
