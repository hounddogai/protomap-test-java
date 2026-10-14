package com.acme.finance.spendctl.receipt.cycle;

/** Where a receipt budget is in its life cycle. */
public enum ReceiptBudgetStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    ReceiptBudgetStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
