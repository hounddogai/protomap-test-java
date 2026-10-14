package com.acme.finance.revrec.contract.assignment;

public final class WeightedContractAssignments {
    private WeightedContractAssignments() {}

    /** Starts a weighted contract assignment in status proposed. */
    public static WeightedContractAssignment newWeightedContractAssignment(String code, String label) {
        return new WeightedContractAssignment(
                code,
                label,
                0.0,
                "",
                "",
                0.0,
                0.0,
                0,
                0.0,
                0,
                "",
                WeightedContractAssignmentStatus.PROPOSED);
    }
}
