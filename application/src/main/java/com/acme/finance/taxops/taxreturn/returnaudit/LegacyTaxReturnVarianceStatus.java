package com.acme.finance.taxops.taxreturn.returnaudit;

/** Where a legacy tax return variance is in its life cycle. */
public enum LegacyTaxReturnVarianceStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    LegacyTaxReturnVarianceStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
