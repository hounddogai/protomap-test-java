package com.acme.finance.cashmgmt.cashposition.forecast;

import java.util.ArrayList;

public final class CashPositionTiers {
    private CashPositionTiers() {}

    /** Starts a cash position tier in status idle. */
    public static CashPositionTier newCashPositionTier(String code, String name) {
        return new CashPositionTier(code, name, 0, "", new ArrayList<>(), 0, CashPositionTierStatus.IDLE);
    }
}
