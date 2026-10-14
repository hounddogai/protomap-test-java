package com.acme.finance.fpna.variance.preference;

/** Where a variance preference is in its life cycle. */
public enum VariancePreferenceStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    VariancePreferenceStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
