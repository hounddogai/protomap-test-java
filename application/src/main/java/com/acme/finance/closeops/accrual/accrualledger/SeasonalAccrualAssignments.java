package com.acme.finance.closeops.accrual.accrualledger;

public final class SeasonalAccrualAssignments {
    private SeasonalAccrualAssignments() {}

    /** Starts a seasonal accrual assignment in status requested. */
    public static SeasonalAccrualAssignment newSeasonalAccrualAssignment(String code, String title) {
        return new SeasonalAccrualAssignment(
                code,
                title,
                0.0,
                "",
                0.0,
                0,
                0,
                SeasonalAccrualAssignmentStatus.REQUESTED);
    }
}
