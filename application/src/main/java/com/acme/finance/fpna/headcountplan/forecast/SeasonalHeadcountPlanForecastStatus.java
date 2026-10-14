package com.acme.finance.fpna.headcountplan.forecast;

/** Where a seasonal headcount plan forecast is in its life cycle. */
public enum SeasonalHeadcountPlanForecastStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    SeasonalHeadcountPlanForecastStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
