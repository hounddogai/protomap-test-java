package com.acme.finance.fpna.planversion.profile;

/** Where a pending plan version budget is in its life cycle. */
public enum PendingPlanVersionBudgetStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    PendingPlanVersionBudgetStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
