package com.acme.finance.revrec.billing.checkpoint;

public final class BillingMilestones {
    private BillingMilestones() {}

    /** Starts a billing milestone in status idle. */
    public static BillingMilestone newBillingMilestone(String code, String label) {
        return new BillingMilestone(code, label, "", 0, 0, "", 0.0, BillingMilestoneStatus.IDLE);
    }
}
