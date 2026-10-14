package com.acme.finance.investor.capitalcall.milestone;

public final class CapitalCallMilestones {
    private CapitalCallMilestones() {}

    /** Starts a capital call milestone in status draft. */
    public static CapitalCallMilestone newCapitalCallMilestone(String code, String label) {
        return new CapitalCallMilestone(code, label, "", "", 0, "", 0, "", 0, 0, CapitalCallMilestoneStatus.DRAFT);
    }
}
