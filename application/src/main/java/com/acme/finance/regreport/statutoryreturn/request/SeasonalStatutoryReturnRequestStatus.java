package com.acme.finance.regreport.statutoryreturn.request;

/** Where a seasonal statutory return request is in its life cycle. */
public enum SeasonalStatutoryReturnRequestStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    SeasonalStatutoryReturnRequestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
