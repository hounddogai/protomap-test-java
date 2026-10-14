package com.acme.finance.fpna.headcountplan.ledger;

/** Where a regional headcount plan ledger is in its life cycle. */
public enum RegionalHeadcountPlanLedgerStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    RegionalHeadcountPlanLedgerStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
