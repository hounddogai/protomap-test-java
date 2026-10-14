package com.acme.finance.fpna.variance.group;

public final class VarianceAssignments {
    private VarianceAssignments() {}

    /** Starts a variance assignment in status proposed. */
    public static VarianceAssignment newVarianceAssignment(String code, String label) {
        return new VarianceAssignment(code, label, 0.0, "", false, "", 0, 0, 0.0, VarianceAssignmentStatus.PROPOSED);
    }
}
