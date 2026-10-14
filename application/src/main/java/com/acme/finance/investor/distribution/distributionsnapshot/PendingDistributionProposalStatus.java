package com.acme.finance.investor.distribution.distributionsnapshot;

/** Where a pending distribution proposal is in its life cycle. */
public enum PendingDistributionProposalStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    PendingDistributionProposalStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
