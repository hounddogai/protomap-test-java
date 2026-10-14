package com.acme.finance.leasing.renewal.assignment;

import java.util.HashMap;

public final class RenewalAssignments {
    private RenewalAssignments() {}

    /** Starts a renewal assignment in status new. */
    public static RenewalAssignment newRenewalAssignment(String code, String label) {
        return new RenewalAssignment(
                code,
                label,
                0,
                false,
                0,
                0,
                0,
                false,
                "",
                new HashMap<>(),
                RenewalAssignmentStatus.NEW);
    }
}
