package com.acme.finance.leasing.paymentschedule.manifest;

/** Where a fallback payment schedule manifest is in its life cycle. */
public enum FallbackPaymentScheduleManifestStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    FallbackPaymentScheduleManifestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
