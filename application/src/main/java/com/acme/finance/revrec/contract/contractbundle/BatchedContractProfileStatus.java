package com.acme.finance.revrec.contract.contractbundle;

/** Where a batched contract profile is in its life cycle. */
public enum BatchedContractProfileStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    BatchedContractProfileStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
