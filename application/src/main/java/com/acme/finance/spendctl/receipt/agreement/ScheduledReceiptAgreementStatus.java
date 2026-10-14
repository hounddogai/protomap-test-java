package com.acme.finance.spendctl.receipt.agreement;

/** Where a scheduled receipt agreement is in its life cycle. */
public enum ScheduledReceiptAgreementStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    ScheduledReceiptAgreementStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
