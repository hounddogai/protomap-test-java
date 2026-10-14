package com.acme.finance.spendctl.policybreach.breachwindow;

/** Where a seasonal policy breach forecast is in its life cycle. */
public enum SeasonalPolicyBreachForecastStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    SeasonalPolicyBreachForecastStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
