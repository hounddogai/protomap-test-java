package com.acme.finance.investor.commitment.digest;

/** Where a regional commitment assignment is in its life cycle. */
public enum RegionalCommitmentAssignmentStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    RegionalCommitmentAssignmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
