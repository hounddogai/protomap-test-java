package com.acme.finance.taxops.provision.request;

public final class RollingProvisionAssignments {
    private RollingProvisionAssignments() {}

    /** Starts a rolling provision assignment in status open. */
    public static RollingProvisionAssignment newRollingProvisionAssignment(String code, String title) {
        return new RollingProvisionAssignment(
                code,
                title,
                "",
                0,
                false,
                0,
                "",
                0.0,
                "",
                0.0,
                0,
                RollingProvisionAssignmentStatus.OPEN);
    }
}
