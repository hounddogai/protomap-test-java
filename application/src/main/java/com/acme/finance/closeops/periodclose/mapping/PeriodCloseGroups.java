package com.acme.finance.closeops.periodclose.mapping;

public final class PeriodCloseGroups {
    private PeriodCloseGroups() {}

    /** Starts a period close group in status idle. */
    public static PeriodCloseGroup newPeriodCloseGroup(String code, String name) {
        return new PeriodCloseGroup(code, name, 0, 0.0, "", "", PeriodCloseGroupStatus.IDLE);
    }
}
