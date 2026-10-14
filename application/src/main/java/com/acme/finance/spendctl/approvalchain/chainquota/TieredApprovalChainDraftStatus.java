package com.acme.finance.spendctl.approvalchain.chainquota;

/** Where a tiered approval chain draft is in its life cycle. */
public enum TieredApprovalChainDraftStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    TieredApprovalChainDraftStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
