package com.acme.finance.credit.limitbreach.agreement;

/** Where a limit breach notice is in its life cycle. */
public enum LimitBreachNoticeStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    LimitBreachNoticeStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
