package com.acme.finance.investor.commitment.proposal;

/** Where a commitment agreement is in its life cycle. */
public enum CommitmentAgreementStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    CommitmentAgreementStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
