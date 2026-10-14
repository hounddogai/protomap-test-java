package com.acme.finance.investor.nav.navoverride;

/** Where a seasonal nav mapping is in its life cycle. */
public enum SeasonalNavMappingStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    SeasonalNavMappingStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
