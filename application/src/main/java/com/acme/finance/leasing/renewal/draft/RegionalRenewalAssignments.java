package com.acme.finance.leasing.renewal.draft;

public final class RegionalRenewalAssignments {
    private RegionalRenewalAssignments() {}

    /** Starts a regional renewal assignment in status idle. */
    public static RegionalRenewalAssignment newRegionalRenewalAssignment(String code, String name) {
        return new RegionalRenewalAssignment(
                code,
                name,
                false,
                "",
                0.0,
                0.0,
                "",
                0,
                "",
                0,
                RegionalRenewalAssignmentStatus.IDLE);
    }
}
