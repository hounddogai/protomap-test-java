package com.acme.finance.investor.capitalcall.claim;

/** Where a manual capital call agreement is in its life cycle. */
public enum ManualCapitalCallAgreementStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    ManualCapitalCallAgreementStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
