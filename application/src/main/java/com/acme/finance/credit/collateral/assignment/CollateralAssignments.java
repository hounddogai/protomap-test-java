package com.acme.finance.credit.collateral.assignment;

public final class CollateralAssignments {
    private CollateralAssignments() {}

    /** Starts a collateral assignment in status requested. */
    public static CollateralAssignment newCollateralAssignment(String code, String label) {
        return new CollateralAssignment(
                code,
                label,
                "",
                0,
                0,
                0.0,
                0.0,
                0.0,
                "",
                0,
                0,
                CollateralAssignmentStatus.REQUESTED);
    }
}
