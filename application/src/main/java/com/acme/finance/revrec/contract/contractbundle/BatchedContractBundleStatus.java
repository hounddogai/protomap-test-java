package com.acme.finance.revrec.contract.contractbundle;

/** Where a batched contract bundle is in its life cycle. */
public enum BatchedContractBundleStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    BatchedContractBundleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
