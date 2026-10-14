package com.acme.finance.revrec.deferral.summary;

public final class DeferralMilestones {
    private DeferralMilestones() {}

    /** Starts a deferral milestone in status new. */
    public static DeferralMilestone newDeferralMilestone(String code, String title) {
        return new DeferralMilestone(code, title, 0, 0, "", DeferralMilestoneStatus.NEW);
    }
}
