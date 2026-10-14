package com.acme.finance.spendctl.policybreach.breachwindow;

public final class WeightedPolicyBreachAssignments {
    private WeightedPolicyBreachAssignments() {}

    /** Starts a weighted policy breach assignment in status draft. */
    public static WeightedPolicyBreachAssignment newWeightedPolicyBreachAssignment(String code, String label) {
        return new WeightedPolicyBreachAssignment(code, label, 0, "", 0.0, WeightedPolicyBreachAssignmentStatus.DRAFT);
    }
}
