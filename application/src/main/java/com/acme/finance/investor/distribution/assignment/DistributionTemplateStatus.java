package com.acme.finance.investor.distribution.assignment;

/** Where a distribution template is in its life cycle. */
public enum DistributionTemplateStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    DistributionTemplateStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
