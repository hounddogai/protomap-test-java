package com.acme.finance.revrec.contract.ledger;

/** Where a primary contract request is in its life cycle. */
public enum PrimaryContractRequestStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    PrimaryContractRequestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
