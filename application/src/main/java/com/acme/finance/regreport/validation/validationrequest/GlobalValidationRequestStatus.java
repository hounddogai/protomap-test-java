package com.acme.finance.regreport.validation.validationrequest;

/** Where a global validation request is in its life cycle. */
public enum GlobalValidationRequestStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    GlobalValidationRequestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
