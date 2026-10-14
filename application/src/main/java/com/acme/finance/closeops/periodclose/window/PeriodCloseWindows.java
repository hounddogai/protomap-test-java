package com.acme.finance.closeops.periodclose.window;

public final class PeriodCloseWindows {
    private PeriodCloseWindows() {}

    /** Starts a period close window in status idle. */
    public static PeriodCloseWindow newPeriodCloseWindow(String code, String name) {
        return new PeriodCloseWindow(code, name, 0.0, 0.0, 0.0, 0, 0, PeriodCloseWindowStatus.IDLE);
    }
}
