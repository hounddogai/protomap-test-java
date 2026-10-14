package com.acme.finance.spendctl.receipt.notice;

/** Where a adaptive receipt notice is in its life cycle. */
public enum AdaptiveReceiptNoticeStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    AdaptiveReceiptNoticeStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
