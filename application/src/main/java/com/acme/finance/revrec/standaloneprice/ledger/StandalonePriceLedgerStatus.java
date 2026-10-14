package com.acme.finance.revrec.standaloneprice.ledger;

/** Where a standalone price ledger is in its life cycle. */
public enum StandalonePriceLedgerStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    StandalonePriceLedgerStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
