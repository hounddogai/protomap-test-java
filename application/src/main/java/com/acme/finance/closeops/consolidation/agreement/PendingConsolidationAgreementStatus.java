package com.acme.finance.closeops.consolidation.agreement;

/** Where a pending consolidation agreement is in its life cycle. */
public enum PendingConsolidationAgreementStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    PendingConsolidationAgreementStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
