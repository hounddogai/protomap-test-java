package com.acme.finance.taxops.withholding.proposal;

/** Where a withholding notice is in its life cycle. */
public enum WithholdingNoticeStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    WithholdingNoticeStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
