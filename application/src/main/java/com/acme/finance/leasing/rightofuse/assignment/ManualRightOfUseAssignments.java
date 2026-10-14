package com.acme.finance.leasing.rightofuse.assignment;

public final class ManualRightOfUseAssignments {
    private ManualRightOfUseAssignments() {}

    /** Starts a manual right of use assignment in status draft. */
    public static ManualRightOfUseAssignment newManualRightOfUseAssignment(String code, String title) {
        return new ManualRightOfUseAssignment(code, title, 0, "", 0, 0.0, 0, 0, ManualRightOfUseAssignmentStatus.DRAFT);
    }
}
