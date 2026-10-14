package com.acme.finance.leasing.renewal.exception;

/** Where a batched renewal rule is in its life cycle. */
public enum BatchedRenewalRuleStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    BatchedRenewalRuleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
