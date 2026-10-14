package com.acme.finance.taxops.provision.agreement;

/** Where a provision mapping is in its life cycle. */
public enum ProvisionMappingStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    ProvisionMappingStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
