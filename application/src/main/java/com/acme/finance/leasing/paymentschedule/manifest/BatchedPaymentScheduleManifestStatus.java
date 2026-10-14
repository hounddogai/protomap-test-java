package com.acme.finance.leasing.paymentschedule.manifest;

/** Where a batched payment schedule manifest is in its life cycle. */
public enum BatchedPaymentScheduleManifestStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    BatchedPaymentScheduleManifestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
