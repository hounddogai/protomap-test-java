package com.acme.finance.regreport.statutoryreturn.template;

/** Where a statutory return cycle is in its life cycle. */
public enum StatutoryReturnCycleStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    StatutoryReturnCycleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
