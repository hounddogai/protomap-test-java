package com.acme.finance.revrec.schedule.defaultschedulenotice;

/** Where a schedule ledger is in its life cycle. */
public enum ScheduleLedgerStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    ScheduleLedgerStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
