package com.acme.finance.closeops.reconciliation.agreement;

/** Where a reconciliation agreement is in its life cycle. */
public enum ReconciliationAgreementStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    ReconciliationAgreementStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
