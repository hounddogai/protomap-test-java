package com.acme.finance.cashmgmt.bankstatement.weightedstatementdraft;

/** Where a legacy bank statement policy is in its life cycle. */
public enum LegacyBankStatementPolicyStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    LegacyBankStatementPolicyStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
