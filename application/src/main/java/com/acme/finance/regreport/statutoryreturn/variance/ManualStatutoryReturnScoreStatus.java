package com.acme.finance.regreport.statutoryreturn.variance;

/** Where a manual statutory return score is in its life cycle. */
public enum ManualStatutoryReturnScoreStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    ManualStatutoryReturnScoreStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
