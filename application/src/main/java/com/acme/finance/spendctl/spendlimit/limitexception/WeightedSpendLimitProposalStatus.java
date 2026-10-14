package com.acme.finance.spendctl.spendlimit.limitexception;

/** Where a weighted spend limit proposal is in its life cycle. */
public enum WeightedSpendLimitProposalStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    WeightedSpendLimitProposalStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
