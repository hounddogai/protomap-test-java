package com.acme.finance.credit.creditline.linemilestone;

public final class FallbackCreditLineMilestones {
    private FallbackCreditLineMilestones() {}

    /** Starts a fallback credit line milestone in status open. */
    public static FallbackCreditLineMilestone newFallbackCreditLineMilestone(String code, String label) {
        return new FallbackCreditLineMilestone(
                code,
                label,
                false,
                0,
                0.0,
                "",
                "",
                FallbackCreditLineMilestoneStatus.OPEN);
    }
}
