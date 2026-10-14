package com.acme.finance.taxops.provision.allocation;

/** Where a provision allocation is in its life cycle. */
public enum ProvisionAllocationStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    ProvisionAllocationStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
