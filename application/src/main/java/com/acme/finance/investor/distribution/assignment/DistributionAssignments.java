package com.acme.finance.investor.distribution.assignment;

public final class DistributionAssignments {
    private DistributionAssignments() {}

    /** Starts a distribution assignment in status created. */
    public static DistributionAssignment newDistributionAssignment(String code, String name) {
        return new DistributionAssignment(
                code,
                name,
                "",
                0,
                0.0,
                false,
                0.0,
                0,
                "",
                "",
                false,
                DistributionAssignmentStatus.CREATED);
    }
}
