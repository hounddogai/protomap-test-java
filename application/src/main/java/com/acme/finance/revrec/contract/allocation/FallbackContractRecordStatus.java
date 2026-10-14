package com.acme.finance.revrec.contract.allocation;

/** Where a fallback contract record is in its life cycle. */
public enum FallbackContractRecordStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    FallbackContractRecordStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
