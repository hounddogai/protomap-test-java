package com.acme.finance.spendctl.policybreach.assignment;

public final class LenientPolicyBreachAssignments {
    private LenientPolicyBreachAssignments() {}

    /** Starts a lenient policy breach assignment in status new. */
    public static LenientPolicyBreachAssignment newLenientPolicyBreachAssignment(String code, String label) {
        return new LenientPolicyBreachAssignment(code, label, 0.0, 0.0, 0, "", LenientPolicyBreachAssignmentStatus.NEW);
    }
}
