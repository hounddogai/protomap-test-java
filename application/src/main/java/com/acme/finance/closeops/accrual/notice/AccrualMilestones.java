package com.acme.finance.closeops.accrual.notice;

public final class AccrualMilestones {
    private AccrualMilestones() {}

    /** Starts a accrual milestone in status requested. */
    public static AccrualMilestone newAccrualMilestone(String code, String label) {
        return new AccrualMilestone(code, label, "", 0, 0.0, "", "", 0.0, 0.0, 0, AccrualMilestoneStatus.REQUESTED);
    }
}
