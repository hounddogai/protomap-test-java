package com.acme.finance.leasing.paymentschedule.group;

/** Where a payment schedule ledger is in its life cycle. */
public enum PaymentScheduleLedgerStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    PaymentScheduleLedgerStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
