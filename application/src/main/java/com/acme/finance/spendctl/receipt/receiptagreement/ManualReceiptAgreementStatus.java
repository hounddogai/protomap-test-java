package com.acme.finance.spendctl.receipt.receiptagreement;

/** Where a manual receipt agreement is in its life cycle. */
public enum ManualReceiptAgreementStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    ManualReceiptAgreementStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
