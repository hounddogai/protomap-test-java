package com.acme.finance.spendctl.spendlimit.proposal;

/** Where a spend limit ledger is in its life cycle. */
public enum SpendLimitLedgerStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    SpendLimitLedgerStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
