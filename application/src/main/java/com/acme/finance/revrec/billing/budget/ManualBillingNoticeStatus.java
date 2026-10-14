package com.acme.finance.revrec.billing.budget;

/** Where a manual billing notice is in its life cycle. */
public enum ManualBillingNoticeStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    ManualBillingNoticeStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
