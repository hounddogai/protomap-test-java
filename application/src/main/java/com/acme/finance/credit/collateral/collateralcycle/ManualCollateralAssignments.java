package com.acme.finance.credit.collateral.collateralcycle;

public final class ManualCollateralAssignments {
    private ManualCollateralAssignments() {}

    /** Starts a manual collateral assignment in status created. */
    public static ManualCollateralAssignment newManualCollateralAssignment(String code, String title) {
        return new ManualCollateralAssignment(code, title, "", 0.0, 0.0, ManualCollateralAssignmentStatus.CREATED);
    }
}
