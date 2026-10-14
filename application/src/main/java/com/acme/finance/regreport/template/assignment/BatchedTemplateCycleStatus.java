package com.acme.finance.regreport.template.assignment;

/** Where a batched template cycle is in its life cycle. */
public enum BatchedTemplateCycleStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    BatchedTemplateCycleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
