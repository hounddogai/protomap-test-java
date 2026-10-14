package com.acme.finance.investor.capitalcall.agreement;

/** Where a capital call agreement is in its life cycle. */
public enum CapitalCallAgreementStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    CapitalCallAgreementStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
