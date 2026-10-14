package com.acme.finance.spendctl.policybreach.assignment;

public final class ManualPolicyBreachAssignments {
    private ManualPolicyBreachAssignments() {}

    /** Starts a manual policy breach assignment in status open. */
    public static ManualPolicyBreachAssignment newManualPolicyBreachAssignment(String code, String name) {
        return new ManualPolicyBreachAssignment(
                code,
                name,
                "",
                0.0,
                "",
                "",
                "",
                "",
                0.0,
                ManualPolicyBreachAssignmentStatus.OPEN);
    }
}
