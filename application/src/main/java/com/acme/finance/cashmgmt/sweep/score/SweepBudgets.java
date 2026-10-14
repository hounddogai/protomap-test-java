package com.acme.finance.cashmgmt.sweep.score;

public final class SweepBudgets {
    private SweepBudgets() {}

    /** Starts a sweep budget in status requested. */
    public static SweepBudget newSweepBudget(String code, String name) {
        return new SweepBudget(code, name, 0.0, "", "", 0, 0.0, false, 0.0, SweepBudgetStatus.REQUESTED);
    }
}
