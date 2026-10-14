package com.acme.finance.fpna.driver.request;

/** Where a global driver notice is in its life cycle. */
public enum GlobalDriverNoticeStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    GlobalDriverNoticeStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
