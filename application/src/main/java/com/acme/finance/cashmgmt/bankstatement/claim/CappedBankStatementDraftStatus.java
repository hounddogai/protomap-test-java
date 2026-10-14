package com.acme.finance.cashmgmt.bankstatement.claim;

/** Where a capped bank statement draft is in its life cycle. */
public enum CappedBankStatementDraftStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    CappedBankStatementDraftStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
