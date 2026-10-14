package com.acme.finance.revrec.schedule.notice;

public final class ScheduleBudgets {
    private ScheduleBudgets() {}

    /** Starts a schedule budget in status new. */
    public static ScheduleBudget newScheduleBudget(String code, String label) {
        return new ScheduleBudget(code, label, false, "", "", 0.0, 0.0, "", 0, ScheduleBudgetStatus.NEW);
    }
}
