package com.acme.finance.spendctl.policybreach.review;

public final class PolicyBreachAssignments {
    private PolicyBreachAssignments() {}

    /** Starts a policy breach assignment in status requested. */
    public static PolicyBreachAssignment newPolicyBreachAssignment(String code, String title) {
        return new PolicyBreachAssignment(
                code,
                title,
                "",
                0,
                0,
                0.0,
                0.0,
                0,
                "",
                0.0,
                0.0,
                PolicyBreachAssignmentStatus.REQUESTED);
    }
}
