package com.acme.finance.spendctl.spendlimit.proposal;

/** Where a strict spend limit proposal is in its life cycle. */
public enum StrictSpendLimitProposalStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    StrictSpendLimitProposalStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
