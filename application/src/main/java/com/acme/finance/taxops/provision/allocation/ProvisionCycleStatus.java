package com.acme.finance.taxops.provision.allocation;

/** Where a provision cycle is in its life cycle. */
public enum ProvisionCycleStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    ProvisionCycleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
