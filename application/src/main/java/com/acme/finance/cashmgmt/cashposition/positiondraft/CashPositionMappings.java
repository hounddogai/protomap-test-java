package com.acme.finance.cashmgmt.cashposition.positiondraft;

public final class CashPositionMappings {
    private CashPositionMappings() {}

    /** Starts a cash position mapping in status proposed. */
    public static CashPositionMapping newCashPositionMapping(String code, String title) {
        return new CashPositionMapping(code, title, 0.0, 0, 0.0, "", "", "", CashPositionMappingStatus.PROPOSED);
    }
}
