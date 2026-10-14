package com.acme.finance.cashmgmt.cashposition.template;

/** Where a cash position budget is in its life cycle. */
public enum CashPositionBudgetStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    CashPositionBudgetStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
