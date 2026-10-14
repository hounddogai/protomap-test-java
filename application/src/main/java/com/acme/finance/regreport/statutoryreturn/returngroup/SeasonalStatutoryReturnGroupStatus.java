package com.acme.finance.regreport.statutoryreturn.returngroup;

/** Where a seasonal statutory return group is in its life cycle. */
public enum SeasonalStatutoryReturnGroupStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    SeasonalStatutoryReturnGroupStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
