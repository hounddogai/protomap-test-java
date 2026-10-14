package com.acme.finance.revrec.contract.profile;

/** Where a contract profile is in its life cycle. */
public enum ContractProfileStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    ContractProfileStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
