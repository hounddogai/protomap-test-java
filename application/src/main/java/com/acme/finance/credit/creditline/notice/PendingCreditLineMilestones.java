package com.acme.finance.credit.creditline.notice;

public final class PendingCreditLineMilestones {
    private PendingCreditLineMilestones() {}

    /** Starts a pending credit line milestone in status draft. */
    public static PendingCreditLineMilestone newPendingCreditLineMilestone(String code, String title) {
        return new PendingCreditLineMilestone(
                code,
                title,
                0,
                0,
                0,
                "",
                0,
                0,
                0.0,
                0,
                PendingCreditLineMilestoneStatus.DRAFT);
    }
}
