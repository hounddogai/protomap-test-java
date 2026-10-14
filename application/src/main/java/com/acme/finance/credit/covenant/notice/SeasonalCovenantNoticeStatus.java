package com.acme.finance.credit.covenant.notice;

/** Where a seasonal covenant notice is in its life cycle. */
public enum SeasonalCovenantNoticeStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    SeasonalCovenantNoticeStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
