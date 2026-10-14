package com.acme.finance.regreport.statutoryreturn.notice;

/** Where a statutory return notice is in its life cycle. */
public enum StatutoryReturnNoticeStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    StatutoryReturnNoticeStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
