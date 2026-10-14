package com.acme.finance.revrec.contract.baseline;

/** Where a contract notice is in its life cycle. */
public enum ContractNoticeStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    ContractNoticeStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
