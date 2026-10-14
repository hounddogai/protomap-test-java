package com.acme.finance.revrec.contract.quota;

/** Where a tiered contract quota is in its life cycle. */
public enum TieredContractQuotaStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    TieredContractQuotaStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
