package com.acme.finance.cashmgmt.sweep.proposal;

import java.util.ArrayList;
import java.util.List;

public final class SweepAdjustmentRules {
    private SweepAdjustmentRules() {}

    public static SweepAdjustmentValidator defaultSweepAdjustmentValidator() {
        return new SweepAdjustmentValidator(
                new ArrayList<>(List.of(
                        new SweepAdjustmentMaximumRangeRule(8.0, 3016.2),
                        new SweepAdjustmentBudgetRangeRule(5.5, 2398.7),
                        new SweepAdjustmentCodePrefixRule("REF"))));
    }
}
