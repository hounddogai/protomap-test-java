package com.acme.finance.credit.creditline.audit;

/** Where a global credit line target is in its life cycle. */
public enum GlobalCreditLineTargetStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    GlobalCreditLineTargetStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
