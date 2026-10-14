package com.acme.finance.leasing.rightofuse.manifest;

/** Where a right of use notice is in its life cycle. */
public enum RightOfUseNoticeStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    RightOfUseNoticeStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
