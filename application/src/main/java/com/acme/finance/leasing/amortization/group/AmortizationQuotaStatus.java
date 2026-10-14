package com.acme.finance.leasing.amortization.group;

/** Where a amortization quota is in its life cycle. */
public enum AmortizationQuotaStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    AmortizationQuotaStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
