package com.acme.finance.leasing.renewal.draft;

public final class DefaultRenewalAssignments {
    private DefaultRenewalAssignments() {}

    /** Starts a default renewal assignment in status idle. */
    public static DefaultRenewalAssignment newDefaultRenewalAssignment(String code, String title) {
        return new DefaultRenewalAssignment(
                code,
                title,
                "",
                "",
                0.0,
                "",
                "",
                "",
                0.0,
                false,
                "",
                DefaultRenewalAssignmentStatus.IDLE);
    }
}
