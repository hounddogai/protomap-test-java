package com.acme.finance.cashmgmt.cashposition.request;

public final class CashPositionProfiles {
    private CashPositionProfiles() {}

    /** Starts a cash position profile in status planned. */
    public static CashPositionProfile newCashPositionProfile(String code, String name) {
        return new CashPositionProfile(code, name, 0.0, 0, "", CashPositionProfileStatus.PLANNED);
    }
}
