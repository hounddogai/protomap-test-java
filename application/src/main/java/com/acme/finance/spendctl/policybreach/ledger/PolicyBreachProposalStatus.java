package com.acme.finance.spendctl.policybreach.ledger;

/** Where a policy breach proposal is in its life cycle. */
public enum PolicyBreachProposalStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    PolicyBreachProposalStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
