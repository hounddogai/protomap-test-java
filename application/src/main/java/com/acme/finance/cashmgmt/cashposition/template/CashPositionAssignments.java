package com.acme.finance.cashmgmt.cashposition.template;

public final class CashPositionAssignments {
    private CashPositionAssignments() {}

    /** Starts a cash position assignment in status proposed. */
    public static CashPositionAssignment newCashPositionAssignment(String code, String label) {
        return new CashPositionAssignment(
                code,
                label,
                "",
                0.0,
                "",
                0.0,
                "",
                0,
                "",
                "",
                CashPositionAssignmentStatus.PROPOSED);
    }
}
