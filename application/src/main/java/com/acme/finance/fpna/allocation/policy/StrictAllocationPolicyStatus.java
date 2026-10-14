package com.acme.finance.fpna.allocation.policy;

/** Where a strict allocation policy is in its life cycle. */
public enum StrictAllocationPolicyStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    StrictAllocationPolicyStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
