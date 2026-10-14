package com.acme.finance.credit.exposure.defaultexposurebundle;

/** Where a legacy exposure bundle is in its life cycle. */
public enum LegacyExposureBundleStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    LegacyExposureBundleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
