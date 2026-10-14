package com.acme.finance.closeops.reconciliation.threshold;

/** Where a reconciliation quota is in its life cycle. */
public enum ReconciliationQuotaStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    ReconciliationQuotaStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
