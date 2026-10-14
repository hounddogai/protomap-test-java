package com.acme.finance.fpna.variance.baseline;

public final class LenientVarianceMilestones {
    private LenientVarianceMilestones() {}

    /** Starts a lenient variance milestone in status requested. */
    public static LenientVarianceMilestone newLenientVarianceMilestone(String code, String label) {
        return new LenientVarianceMilestone(
                code,
                label,
                0.0,
                0,
                0,
                0,
                0,
                "",
                0,
                "",
                LenientVarianceMilestoneStatus.REQUESTED);
    }
}
