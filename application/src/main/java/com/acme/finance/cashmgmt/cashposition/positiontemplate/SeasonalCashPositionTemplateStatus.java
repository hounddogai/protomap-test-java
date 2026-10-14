package com.acme.finance.cashmgmt.cashposition.positiontemplate;

/** Where a seasonal cash position template is in its life cycle. */
public enum SeasonalCashPositionTemplateStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    SeasonalCashPositionTemplateStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
