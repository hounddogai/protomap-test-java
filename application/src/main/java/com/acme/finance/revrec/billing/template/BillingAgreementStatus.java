package com.acme.finance.revrec.billing.template;

/** Where a billing agreement is in its life cycle. */
public enum BillingAgreementStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    BillingAgreementStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
