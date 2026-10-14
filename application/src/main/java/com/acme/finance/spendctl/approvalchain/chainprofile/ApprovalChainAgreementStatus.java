package com.acme.finance.spendctl.approvalchain.chainprofile;

/** Where a approval chain agreement is in its life cycle. */
public enum ApprovalChainAgreementStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    ApprovalChainAgreementStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
