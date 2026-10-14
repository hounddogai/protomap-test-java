package com.acme.finance.regreport.validation.validationtemplate;

/** Where a weighted validation plan is in its life cycle. */
public enum WeightedValidationPlanStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    WeightedValidationPlanStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
