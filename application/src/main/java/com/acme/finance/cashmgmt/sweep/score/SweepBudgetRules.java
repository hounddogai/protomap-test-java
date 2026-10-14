package com.acme.finance.cashmgmt.sweep.score;

import java.util.ArrayList;
import java.util.List;

public final class SweepBudgetRules {
    private SweepBudgetRules() {}

    public static SweepBudgetValidator defaultSweepBudgetValidator() {
        return new SweepBudgetValidator(
                new ArrayList<>(List.of(
                        new SweepBudgetCodeLengthRule(32),
                        new SweepBudgetSourceLengthRule(80),
                        new SweepBudgetPinnedGuardRule(7.3),
                        new SweepBudgetTaxRateRangeRule(3.5, 4751.1))));
    }
}
