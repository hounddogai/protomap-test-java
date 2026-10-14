package com.acme.finance.taxops.taxreturn.assignment;

public final class TaxReturnAssignments {
    private TaxReturnAssignments() {}

    /** Starts a tax return assignment in status draft. */
    public static TaxReturnAssignment newTaxReturnAssignment(String code, String name) {
        return new TaxReturnAssignment(code, name, 0.0, "", 0.0, 0.0, 0, 0.0, "", 0, TaxReturnAssignmentStatus.DRAFT);
    }
}
