package com.acme.finance.cashmgmt.sweep.sweepcycle;

import java.util.ArrayList;
import java.util.List;

public final class StrictSweepCycleRules {
    private StrictSweepCycleRules() {}

    public static StrictSweepCycleValidator defaultStrictSweepCycleValidator() {
        return new StrictSweepCycleValidator(
                new ArrayList<>(List.of(
                        new StrictSweepCycleAllowedPhoneRule(new ArrayList<>(List.of("global"))),
                        new StrictSweepCycleLabelLengthRule(64),
                        new StrictSweepCycleRequiredCodeRule("strict sweep cycle needs a value"),
                        new StrictSweepCycleRequiredLabelRule("strict sweep cycle needs a value"))));
    }
}
