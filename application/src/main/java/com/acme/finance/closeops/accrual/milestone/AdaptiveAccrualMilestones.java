package com.acme.finance.closeops.accrual.milestone;

public final class AdaptiveAccrualMilestones {
    private AdaptiveAccrualMilestones() {}

    /** Starts a adaptive accrual milestone in status idle. */
    public static AdaptiveAccrualMilestone newAdaptiveAccrualMilestone(String code, String label) {
        return new AdaptiveAccrualMilestone(code, label, 0, false, 0, false, AdaptiveAccrualMilestoneStatus.IDLE);
    }
}
