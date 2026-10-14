package com.acme.finance.taxops.provision.provisionprofile;

/** Where a pending provision profile is in its life cycle. */
public enum PendingProvisionProfileStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    PendingProvisionProfileStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
