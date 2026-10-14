package com.acme.finance.revrec.contract.agreement;

/** Where a contract segment is in its life cycle. */
public enum ContractSegmentStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    ContractSegmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
