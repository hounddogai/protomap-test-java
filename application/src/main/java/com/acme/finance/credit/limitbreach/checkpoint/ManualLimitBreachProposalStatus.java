package com.acme.finance.credit.limitbreach.checkpoint;

/** Where a manual limit breach proposal is in its life cycle. */
public enum ManualLimitBreachProposalStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    ManualLimitBreachProposalStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
