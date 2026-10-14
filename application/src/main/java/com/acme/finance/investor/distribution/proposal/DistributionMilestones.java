package com.acme.finance.investor.distribution.proposal;

public final class DistributionMilestones {
    private DistributionMilestones() {}

    /** Starts a distribution milestone in status planned. */
    public static DistributionMilestone newDistributionMilestone(String code, String name) {
        return new DistributionMilestone(code, name, 0, 0, false, "", DistributionMilestoneStatus.PLANNED);
    }
}
