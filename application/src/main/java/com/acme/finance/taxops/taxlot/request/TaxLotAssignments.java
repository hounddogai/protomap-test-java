package com.acme.finance.taxops.taxlot.request;

public final class TaxLotAssignments {
    private TaxLotAssignments() {}

    /** Starts a tax lot assignment in status proposed. */
    public static TaxLotAssignment newTaxLotAssignment(String code, String name) {
        return new TaxLotAssignment(code, name, 0.0, 0, "", TaxLotAssignmentStatus.PROPOSED);
    }
}
