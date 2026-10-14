package com.acme.finance.taxops.nexus.ledger;

/** Where a scheduled nexus ledger is in its life cycle. */
public enum ScheduledNexusLedgerStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    ScheduledNexusLedgerStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
