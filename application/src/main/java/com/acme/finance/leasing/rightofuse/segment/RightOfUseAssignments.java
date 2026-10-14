package com.acme.finance.leasing.rightofuse.segment;

public final class RightOfUseAssignments {
    private RightOfUseAssignments() {}

    /** Starts a right of use assignment in status draft. */
    public static RightOfUseAssignment newRightOfUseAssignment(String code, String name) {
        return new RightOfUseAssignment(code, name, 0, 0, "", 0.0, "", "", RightOfUseAssignmentStatus.DRAFT);
    }
}
