package com.acme.finance.leasing.rightofuse.assignment;

public final class LegacyRightOfUseAssignments {
    private LegacyRightOfUseAssignments() {}

    /** Starts a legacy right of use assignment in status draft. */
    public static LegacyRightOfUseAssignment newLegacyRightOfUseAssignment(String code, String name) {
        return new LegacyRightOfUseAssignment(code, name, 0.0, "", false, LegacyRightOfUseAssignmentStatus.DRAFT);
    }
}
