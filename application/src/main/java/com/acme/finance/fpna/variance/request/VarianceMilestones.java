package com.acme.finance.fpna.variance.request;

public final class VarianceMilestones {
    private VarianceMilestones() {}

    /** Starts a variance milestone in status open. */
    public static VarianceMilestone newVarianceMilestone(String code, String name) {
        return new VarianceMilestone(code, name, 0, "", "", false, 0.0, "", 0.0, VarianceMilestoneStatus.OPEN);
    }
}
