package com.acme.finance.revrec.contract.profile;

/** Where a global contract quota is in its life cycle. */
public enum GlobalContractQuotaStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    GlobalContractQuotaStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
