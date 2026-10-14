package com.acme.finance.investor.commitment.digest;

/** Where a manual commitment group is in its life cycle. */
public enum ManualCommitmentGroupStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    ManualCommitmentGroupStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
