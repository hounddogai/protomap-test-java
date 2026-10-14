package com.acme.finance.closeops.elimination.rule;

/** Where a elimination plan is in its life cycle. */
public enum EliminationPlanStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    EliminationPlanStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
