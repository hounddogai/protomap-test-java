package com.acme.finance.revrec.contract.bundle;

/** Where a contract adjustment is in its life cycle. */
public enum ContractAdjustmentStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    ContractAdjustmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
