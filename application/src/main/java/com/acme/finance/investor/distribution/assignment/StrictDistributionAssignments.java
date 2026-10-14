package com.acme.finance.investor.distribution.assignment;

public final class StrictDistributionAssignments {
    private StrictDistributionAssignments() {}

    /** Starts a strict distribution assignment in status planned. */
    public static StrictDistributionAssignment newStrictDistributionAssignment(String code, String name) {
        return new StrictDistributionAssignment(
                code,
                name,
                0.0,
                0,
                "",
                "",
                "",
                "",
                0.0,
                "",
                0,
                StrictDistributionAssignmentStatus.PLANNED);
    }
}
