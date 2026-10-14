package com.acme.finance.taxops.provision.reservation;

public final class ProvisionAssignments {
    private ProvisionAssignments() {}

    /** Starts a provision assignment in status draft. */
    public static ProvisionAssignment newProvisionAssignment(String code, String label) {
        return new ProvisionAssignment(code, label, 0, "", 0.0, 0, 0, 0, false, 0, 0, ProvisionAssignmentStatus.DRAFT);
    }
}
