package com.acme.finance.spendctl.spendlimit.window;

/** Where a spend limit proposal is in its life cycle. */
public enum SpendLimitProposalStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    SpendLimitProposalStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
