package com.acme.finance.leasing.renewal.claim;

public final class RenewalMilestones {
    private RenewalMilestones() {}

    /** Starts a renewal milestone in status proposed. */
    public static RenewalMilestone newRenewalMilestone(String code, String label) {
        return new RenewalMilestone(code, label, 0, 0.0, 0, false, "", RenewalMilestoneStatus.PROPOSED);
    }
}
