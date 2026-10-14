package com.acme.finance.revrec.deferral.tier;

public final class CappedDeferralMilestones {
    private CappedDeferralMilestones() {}

    /** Starts a capped deferral milestone in status created. */
    public static CappedDeferralMilestone newCappedDeferralMilestone(String code, String label) {
        return new CappedDeferralMilestone(
                code,
                label,
                "",
                0,
                0,
                0,
                0.0,
                0.0,
                "",
                CappedDeferralMilestoneStatus.CREATED);
    }
}
