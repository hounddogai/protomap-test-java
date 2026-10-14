package com.acme.finance.spendctl.receipt.review;

/** Where a weighted receipt rule is in its life cycle. */
public enum WeightedReceiptRuleStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    WeightedReceiptRuleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
