package com.acme.finance.closeops.periodclose.window;

public final class PeriodCloseDrafts {
    private PeriodCloseDrafts() {}

    /** Starts a period close draft in status created. */
    public static PeriodCloseDraft newPeriodCloseDraft(String code, String label) {
        return new PeriodCloseDraft(code, label, false, 0.0, "", 0, "", PeriodCloseDraftStatus.CREATED);
    }
}
