package com.acme.finance.credit.creditline.quota;

/** Where a pending credit line quota is in its life cycle. */
public enum PendingCreditLineQuotaStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    PendingCreditLineQuotaStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
