package com.acme.finance.spendctl.receipt.receiptscore;

/** Where a receipt forecast is in its life cycle. */
public enum ReceiptForecastStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    ReceiptForecastStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
