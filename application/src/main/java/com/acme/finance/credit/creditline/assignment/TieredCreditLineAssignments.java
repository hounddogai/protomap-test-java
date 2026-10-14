package com.acme.finance.credit.creditline.assignment;

public final class TieredCreditLineAssignments {
    private TieredCreditLineAssignments() {}

    /** Starts a tiered credit line assignment in status planned. */
    public static TieredCreditLineAssignment newTieredCreditLineAssignment(String code, String name) {
        return new TieredCreditLineAssignment(code, name, "", "", 0, "", 0.0, TieredCreditLineAssignmentStatus.PLANNED);
    }
}
