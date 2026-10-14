package com.acme.finance.credit.exposure.proposal;

/** Where a exposure proposal is in its life cycle. */
public enum ExposureProposalStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    ExposureProposalStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
