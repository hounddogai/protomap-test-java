package com.acme.finance.credit.creditline.score;

/** Where a credit line score is in its life cycle. */
public enum CreditLineScoreStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    CreditLineScoreStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
