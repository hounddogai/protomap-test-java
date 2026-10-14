package com.acme.finance.fpna.scenario.variance;

/** Where a batched scenario override is in its life cycle. */
public enum BatchedScenarioOverrideStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    BatchedScenarioOverrideStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
