package com.acme.finance.taxops.taxreturn.policy;

/** Where a seasonal tax return template is in its life cycle. */
public enum SeasonalTaxReturnTemplateStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    SeasonalTaxReturnTemplateStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
