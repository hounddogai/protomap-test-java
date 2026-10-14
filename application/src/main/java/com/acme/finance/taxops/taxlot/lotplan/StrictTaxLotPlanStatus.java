package com.acme.finance.taxops.taxlot.lotplan;

/** Where a strict tax lot plan is in its life cycle. */
public enum StrictTaxLotPlanStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    StrictTaxLotPlanStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
